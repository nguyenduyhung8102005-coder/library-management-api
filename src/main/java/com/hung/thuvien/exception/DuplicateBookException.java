package com.hung.thuvien.exception;


public class DuplicateBookException extends RuntimeException{
    public DuplicateBookException(String title, String author){
        super("Sách '" + title + "' của tác giả '" + author + "' đã tồn tại");
    }
}
