package com.DAO;

import java.util.List;

import com.entity.BookDtls;

public interface BookDAO {

    public List<BookDtls> getAllBooks();

    public List<BookDtls> getRecentBooks();

    public List<BookDtls> getNewBooks();

    public List<BookDtls> getOldBooks();

    public BookDtls getBookById(int id);

    public boolean updateEditBooks(BookDtls b);

    public boolean deleteBooks(int id);
}