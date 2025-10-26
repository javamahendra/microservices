package com.app.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;
@Data
public class Base {

    @Id
    private String id;
    @CreatedDate
    @Field("created_date")
    private Date createdDate;
    @LastModifiedDate
    @Field("updated_date")
    private Date updatedDate;
}
