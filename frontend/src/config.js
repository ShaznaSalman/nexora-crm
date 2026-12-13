// Module definitions shared by the sidebar, tables and forms. Generated: edit spec.js and re-run the generator.
const config = {
  "name": "Nexora CRM",
  "title": "Customer Relationship Management",
  "accent": "#7c3aed",
  "reports": [
    {
      "label": "Pipeline report (PDF)",
      "url": "/reports/pipeline.pdf",
      "file": "pipeline-report.pdf"
    }
  ],
  "entities": [
    {
      "key": "accounts",
      "path": "accounts",
      "label": "Accounts",
      "group": "Customers",
      "title": "name",
      "singular": "Account",
      "statusField": "industry",
      "sumField": null,
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "name",
          "type": "string",
          "label": "Company",
          "required": true,
          "readOnly": false
        },
        {
          "name": "industry",
          "type": "enum",
          "label": "Industry",
          "required": false,
          "readOnly": false,
          "values": [
            "TECHNOLOGY",
            "RETAIL",
            "FINANCE",
            "HEALTHCARE",
            "MANUFACTURING",
            "OTHER"
          ]
        },
        {
          "name": "website",
          "type": "string",
          "label": "Website",
          "required": false,
          "readOnly": false
        },
        {
          "name": "phone",
          "type": "string",
          "label": "Phone",
          "required": false,
          "readOnly": false
        },
        {
          "name": "annualRevenue",
          "type": "number",
          "label": "Annual Revenue",
          "required": false,
          "readOnly": false
        },
        {
          "name": "owner",
          "type": "string",
          "label": "Account Owner",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "contacts",
      "path": "contacts",
      "label": "Contacts",
      "group": "Customers",
      "title": "firstName",
      "singular": "Contact",
      "statusField": null,
      "sumField": null,
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "firstName",
          "type": "string",
          "label": "First Name",
          "required": true,
          "readOnly": false
        },
        {
          "name": "lastName",
          "type": "string",
          "label": "Last Name",
          "required": false,
          "readOnly": false
        },
        {
          "name": "email",
          "type": "email",
          "label": "Email",
          "required": false,
          "readOnly": false
        },
        {
          "name": "phone",
          "type": "string",
          "label": "Phone",
          "required": false,
          "readOnly": false
        },
        {
          "name": "accountId",
          "type": "ref",
          "label": "Account",
          "required": false,
          "readOnly": false,
          "refPath": "accounts",
          "refDisplay": [
            "name"
          ],
          "displayField": "accountName"
        },
        {
          "name": "jobTitle",
          "type": "string",
          "label": "Job Title",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "leads",
      "path": "leads",
      "label": "Leads",
      "group": "Sales",
      "title": "name",
      "singular": "Lead",
      "statusField": "status",
      "sumField": "estimatedValue",
      "actions": [
        {
          "label": "Convert",
          "path": "convert",
          "roles": [
            "ADMIN",
            "MANAGER"
          ],
          "confirm": "Convert this lead into an account, contact and deal?",
          "showWhen": {
            "field": "status",
            "values": [
              "NEW",
              "CONTACTED",
              "QUALIFIED"
            ]
          }
        }
      ],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "name",
          "type": "string",
          "label": "Name",
          "required": true,
          "readOnly": false
        },
        {
          "name": "company",
          "type": "string",
          "label": "Company",
          "required": false,
          "readOnly": false
        },
        {
          "name": "email",
          "type": "email",
          "label": "Email",
          "required": false,
          "readOnly": false
        },
        {
          "name": "source",
          "type": "enum",
          "label": "Source",
          "required": false,
          "readOnly": false,
          "values": [
            "WEBSITE",
            "REFERRAL",
            "EVENT",
            "COLD_CALL",
            "SOCIAL"
          ]
        },
        {
          "name": "status",
          "type": "enum",
          "label": "Status",
          "required": false,
          "readOnly": false,
          "values": [
            "NEW",
            "CONTACTED",
            "QUALIFIED",
            "CONVERTED",
            "LOST"
          ]
        },
        {
          "name": "estimatedValue",
          "type": "number",
          "label": "Est. Value",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "deals",
      "path": "deals",
      "label": "Deals",
      "group": "Sales",
      "title": "title",
      "singular": "Deal",
      "statusField": "stage",
      "sumField": "amount",
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": {
        "field": "stage",
        "title": "title",
        "subtitle": "accountName",
        "amount": "amount"
      },
      "fields": [
        {
          "name": "title",
          "type": "string",
          "label": "Deal",
          "required": true,
          "readOnly": false
        },
        {
          "name": "accountId",
          "type": "ref",
          "label": "Account",
          "required": false,
          "readOnly": false,
          "refPath": "accounts",
          "refDisplay": [
            "name"
          ],
          "displayField": "accountName"
        },
        {
          "name": "amount",
          "type": "number",
          "label": "Amount",
          "required": false,
          "readOnly": false
        },
        {
          "name": "stage",
          "type": "enum",
          "label": "Stage",
          "required": false,
          "readOnly": false,
          "values": [
            "PROSPECTING",
            "PROPOSAL",
            "NEGOTIATION",
            "WON",
            "LOST"
          ]
        },
        {
          "name": "probability",
          "type": "int",
          "label": "Probability %",
          "required": false,
          "readOnly": true
        },
        {
          "name": "closeDate",
          "type": "date",
          "label": "Close Date",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "activities",
      "path": "activities",
      "label": "Activities",
      "group": "Engagement",
      "title": "subject",
      "singular": "Activity",
      "statusField": "type",
      "sumField": null,
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "subject",
          "type": "string",
          "label": "Subject",
          "required": true,
          "readOnly": false
        },
        {
          "name": "type",
          "type": "enum",
          "label": "Type",
          "required": false,
          "readOnly": false,
          "values": [
            "CALL",
            "EMAIL",
            "MEETING",
            "TASK"
          ]
        },
        {
          "name": "accountId",
          "type": "ref",
          "label": "Account",
          "required": false,
          "readOnly": false,
          "refPath": "accounts",
          "refDisplay": [
            "name"
          ],
          "displayField": "accountName"
        },
        {
          "name": "dueDate",
          "type": "date",
          "label": "Due Date",
          "required": false,
          "readOnly": false
        },
        {
          "name": "completed",
          "type": "boolean",
          "label": "Completed",
          "required": false,
          "readOnly": false
        },
        {
          "name": "notes",
          "type": "text",
          "label": "Notes",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "campaigns",
      "path": "campaigns",
      "label": "Campaigns",
      "group": "Marketing",
      "title": "name",
      "singular": "Campaign",
      "statusField": "channel",
      "sumField": "budget",
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "name",
          "type": "string",
          "label": "Name",
          "required": true,
          "readOnly": false
        },
        {
          "name": "channel",
          "type": "enum",
          "label": "Channel",
          "required": false,
          "readOnly": false,
          "values": [
            "EMAIL",
            "SOCIAL",
            "SEARCH",
            "EVENT"
          ]
        },
        {
          "name": "startDate",
          "type": "date",
          "label": "Start",
          "required": false,
          "readOnly": false
        },
        {
          "name": "endDate",
          "type": "date",
          "label": "End",
          "required": false,
          "readOnly": false
        },
        {
          "name": "budget",
          "type": "number",
          "label": "Budget",
          "required": false,
          "readOnly": false
        },
        {
          "name": "leadsGenerated",
          "type": "int",
          "label": "Leads Generated",
          "required": false,
          "readOnly": false
        }
      ]
    },
    {
      "key": "tickets",
      "path": "tickets",
      "label": "Support Tickets",
      "group": "Service",
      "title": "subject",
      "singular": "Ticket",
      "statusField": "status",
      "sumField": null,
      "actions": [],
      "pageActions": [],
      "pdf": null,
      "board": null,
      "fields": [
        {
          "name": "subject",
          "type": "string",
          "label": "Subject",
          "required": true,
          "readOnly": false
        },
        {
          "name": "accountId",
          "type": "ref",
          "label": "Account",
          "required": false,
          "readOnly": false,
          "refPath": "accounts",
          "refDisplay": [
            "name"
          ],
          "displayField": "accountName"
        },
        {
          "name": "priority",
          "type": "enum",
          "label": "Priority",
          "required": false,
          "readOnly": false,
          "values": [
            "LOW",
            "MEDIUM",
            "HIGH",
            "URGENT"
          ]
        },
        {
          "name": "status",
          "type": "enum",
          "label": "Status",
          "required": false,
          "readOnly": false,
          "values": [
            "OPEN",
            "IN_PROGRESS",
            "RESOLVED",
            "CLOSED"
          ]
        },
        {
          "name": "assignee",
          "type": "string",
          "label": "Assignee",
          "required": false,
          "readOnly": false
        },
        {
          "name": "description",
          "type": "text",
          "label": "Description",
          "required": false,
          "readOnly": false
        }
      ]
    }
  ]
};

export const usersEntity = {
  "key": "users",
  "path": "users",
  "label": "Users",
  "group": "Administration",
  "title": "username",
  "singular": "User",
  "adminOnly": true,
  "actions": [],
  "pageActions": [],
  "pdf": null,
  "fields": [
    {
      "name": "username",
      "type": "string",
      "label": "Username",
      "required": true
    },
    {
      "name": "fullName",
      "type": "string",
      "label": "Full Name",
      "required": true
    },
    {
      "name": "role",
      "type": "enum",
      "label": "Role",
      "values": [
        "STAFF",
        "MANAGER",
        "ADMIN"
      ]
    },
    {
      "name": "mustChangePassword",
      "type": "boolean",
      "label": "Must change password",
      "readOnly": true
    },
    {
      "name": "password",
      "type": "password",
      "label": "Password (user must change it at next sign-in)"
    }
  ]
};

export const auditEntity = {
  "key": "auditLog",
  "path": "audit-log",
  "label": "Audit log",
  "group": "Administration",
  "title": "summary",
  "singular": "Entry",
  "readOnly": true,
  "noSort": true,
  "actions": [],
  "pageActions": [],
  "pdf": null,
  "fields": [
    {
      "name": "createdAt",
      "type": "datetime",
      "label": "When"
    },
    {
      "name": "user",
      "type": "string",
      "label": "User"
    },
    {
      "name": "action",
      "type": "string",
      "label": "Action"
    },
    {
      "name": "collection",
      "type": "string",
      "label": "Module"
    },
    {
      "name": "summary",
      "type": "text",
      "label": "Change"
    }
  ]
};

export const notificationsEntity = {
  "key": "notifications",
  "path": "notifications",
  "label": "Email alerts",
  "group": "Administration",
  "title": "subject",
  "singular": "Alert",
  "readOnly": true,
  "noSort": true,
  "actions": [],
  "pageActions": [],
  "pdf": null,
  "fields": [
    {
      "name": "createdAt",
      "type": "datetime",
      "label": "When"
    },
    {
      "name": "type",
      "type": "string",
      "label": "Type"
    },
    {
      "name": "to",
      "type": "string",
      "label": "To"
    },
    {
      "name": "subject",
      "type": "string",
      "label": "Subject"
    },
    {
      "name": "status",
      "type": "string",
      "label": "Status"
    }
  ]
};

export default config;
