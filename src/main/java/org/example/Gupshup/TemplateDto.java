package Gupshup;

import java.util.List;

public class TemplateDto {

    private String id;
    private List<String> params;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<String> getParams() { return params; }
    public void setParams(List<String> params) { this.params = params; }
}