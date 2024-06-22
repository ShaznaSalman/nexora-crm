package com.nexora.crm.files;

import com.nexora.crm.audit.AuditService;
import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.exception.BadRequestException;
import com.nexora.crm.exception.ResourceNotFoundException;
import com.nexora.crm.model.BaseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.util.*;

