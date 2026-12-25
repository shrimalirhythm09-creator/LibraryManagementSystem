package com.LibraryManagementSystem.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponse<T> {

    private List<T> content;
    private int  pageNumbers;
    private int pageSize;
    private Long totalElements;
    private int totalPages;
    private boolean last;
    private boolean first;
    private  boolean empty;

}
