package com.example.votify.presentation.viewModels;

import java.util.List;

public class SubthemeViewModel {
    private Long id;
    private String name;
    private List<FlowViewModel> flows;

    public SubthemeViewModel() {
    }

    public SubthemeViewModel(Long id, String name) {
        this.id = id;
        this.name = name;;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<FlowViewModel> getFlows() {
        return flows;
    }

    public void setFlows(List<FlowViewModel> flows) {
        this.flows = flows;
    }

    @Override
    public String toString() {
        return "SubthemeViewModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", flows=" + flows +
                '}';
    }
}
