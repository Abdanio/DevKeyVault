package com.abdanio.devkeyvault.model;

public class ModelApi {
    private int id;
    private String serviceName;
    private String apiKey;
    private String category;

    // Constructor
    public ModelApi(int id, String serviceName, String apiKey, String category) {
        this.id = id;
        this.serviceName = serviceName;
        this.apiKey = apiKey;
        this.category = category;
    }

    // Getter (Penting untuk mengambil data)
    public int getId() { return id; }
    public String getServiceName() { return serviceName; }
    public String getApiKey() { return apiKey; }
    public String getCategory() { return category; }
}