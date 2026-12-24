package com.flowforge.backend.model;

public class Job{
    private Long id;
    private String name;
    private String type;
    private JobStatus status;


    public Job(Long id,String name,String type, JobStatus status){
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getType(){
        return type;
    }
    
    public void setType(String type){
        this.type = type;
    }

    public JobStatus getStatus(){
        return status;
    }

    public void setStatus(JobStatus status){
        this.status = status;
    }

    @Override
    public String toString() {
        return "Job{id=" + id
            + ", name='" + name + "'"
            + ", type='" + type + "'"
            + ", status=" + status + "}";
    }
}