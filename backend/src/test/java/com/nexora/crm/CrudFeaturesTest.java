package com.nexora.crm;

import com.nexora.crm.exception.BadRequestException;
import com.nexora.crm.model.Contact;
import com.nexora.crm.service.AccountService;
import com.nexora.crm.service.ContactService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {"spring.profiles.active=dev", "app.firebase.credentials=", "app.files.local-dir=target/test-uploads"})
@AutoConfigureMockMvc
class CrudFeaturesTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    AccountService accountService;
    @Autowired
    ContactService contactService;

    @Test
    void pagingReturnsOnePageAndTheTotal() {
        long total = accountService.repository().count();
        var page = accountService.page(null, 0, 1, "name", "asc");
        assertThat(page.content()).hasSize(1);
        assertThat(page.totalElements()).isEqualTo(total);
        assertThat(page.totalPages()).isEqualTo((int) total);
    }

    @Test
    void sortingWorksBothWays() {
        var asc = accountService.page(null, 0, 100, "name", "asc").content();
        var desc = accountService.page(null, 0, 100, "name", "desc").content();
        assertThat(asc.get(0).getId()).isEqualTo(desc.get(desc.size() - 1).getId());
    }

    @Test
    void linksToUnknownRecordsAreRejected() {
        Contact e = new Contact();
        e.setAccountId("no-such-id");
        assertThatThrownBy(() -> contactService.create(e)).isInstanceOf(BadRequestException.class);
    }

    @Test
    @WithMockUser(roles = "STAFF")
    void csvExportHasAHeaderRow() throws Exception {
        String csv = mvc.perform(get("/api/accounts/export.csv"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"accounts.csv\""))
                .andReturn().getResponse().getContentAsString();
        assertThat(csv.lines().findFirst().orElse("")).contains("id").contains("name");
    }
}
