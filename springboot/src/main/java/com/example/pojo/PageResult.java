package com.example.pojo;

import lombok.Data;

import java.util.List;
@Data
public class PageResult<T> {
    private int total;
    private List<T> items;

    public PageResult(int total, List<T> items) {
        this.total = total;
        this.items = items;
    }

    // Getter 方法（必须存在，否则 JSON 序列化失败）
    public int getTotal() { return total; }
    public List<T> getItems() { return items; }
}