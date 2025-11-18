package com.example.demo.Models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;



@Getter
@Setter
public class BaseModel {

    private Long id;
    private Date createdAt;
    private Date updatedAt;
    private boolean isDeleted;

//    public BaseModel(Long id, Date createdAt, Date updatedAt, boolean isDeleted) {
//        this.id = id;
//        this.createdAt = createdAt;
//        this.updatedAt = updatedAt;
//        this.isDeleted = isDeleted;
//    }

//    public static BaseModelBuilder builder() {
//        return new BaseModelBuilder();
//    }
//
//    ;
//
//    public Long getId() {
//        return this.id;
//    }
//
//    public Date getCreatedAt() {
//        return this.createdAt;
//    }
//
//    public Date getUpdatedAt() {
//        return this.updatedAt;
//    }
//
//    public boolean isDeleted() {
//        return this.isDeleted;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public void setCreatedAt(Date createdAt) {
//        this.createdAt = createdAt;
//    }
//
//    public void setUpdatedAt(Date updatedAt) {
//        this.updatedAt = updatedAt;
//    }
//
//    public void setDeleted(boolean isDeleted) {
//        this.isDeleted = isDeleted;
//    }
//
//    public static class BaseModelBuilder {
//        private Long id;
//        private Date createdAt;
//        private Date updatedAt;
//        private boolean isDeleted;
//
//        BaseModelBuilder() {
//        }
//
//        public BaseModelBuilder id(Long id) {
//            this.id = id;
//            return this;
//        }
//
//        public BaseModelBuilder createdAt(Date createdAt) {
//            this.createdAt = createdAt;
//            return this;
//        }
//
//        public BaseModelBuilder updatedAt(Date updatedAt) {
//            this.updatedAt = updatedAt;
//            return this;
//        }
//
//        public BaseModelBuilder isDeleted(boolean isDeleted) {
//            this.isDeleted = isDeleted;
//            return this;
//        }
//
//        public BaseModel build() {
//            return new BaseModel(this.id, this.createdAt, this.updatedAt, this.isDeleted);
//        }
//
//        public String toString() {
//            return "BaseModel.BaseModelBuilder(id=" + this.id + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", isDeleted=" + this.isDeleted + ")";
//        }
//    }
}
