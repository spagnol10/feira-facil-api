package com.aktie.feira.domain.dtos.utils;

import java.util.List;

public class PageResultDTO<T> {
    private List<T> data;
    private int totalPages;
    private int totalItems;
    private int currentPage;

    public <E> PageResultDTO(PageResultDTO<E> pageResult, List<T> data) {
        this.data = data;
        this.totalPages = pageResult.getTotalPages();
        this.totalItems = pageResult.getTotalItems();
        this.currentPage = pageResult.getCurrentPage();
    }

    public PageResultDTO(List<T> data, int totalPages, int totalItems, int currentPage) {
        this.data = data;
        this.totalPages = totalPages;
        this.totalItems = totalItems;
        this.currentPage = currentPage;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

}
