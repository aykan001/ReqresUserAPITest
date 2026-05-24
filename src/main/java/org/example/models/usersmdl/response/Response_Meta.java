package org.example.models.usersmdl.response;

import lombok.Data;
import org.example.models.usersmdl.response._mtaCta._MetaCta;

@Data
public class Response_Meta {
    private String powered_by;
    private String docs_url;
    private String upgrade_url;
    private String example_url;
    private String variant;
    private String message;
    private _MetaCta cta;
    private String context;
}
