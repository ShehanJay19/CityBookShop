package com.citybookshop.util;
import com.citybookshop.model.Book;
import com.citybookshop.model.User;
import javafx.scene.control.Alert;
import java.util.List;

import java.io.*;
import java.util.*;

public class FileUtil {

    private static final String USER_FILE = "users.txt";

    public static List<User> loadUsers() {

        List<User> users = new ArrayList<>();

        try {
            File file = new File(USER_FILE);

            if (!file.exists()) {
                file.createNewFile();
                return users;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                users.add(User.fromFileString(sc.nextLine()));
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

    public static void saveUser(User user) {

        try {
            FileWriter fw = new FileWriter(USER_FILE, true);
            fw.write(user.toFileString() + "\n");
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private static final String BOOK_FILE = "books.txt";

    public static List<Book> loadBooks() {

        List<Book> books = new ArrayList<>();

        try {
            File file = new File(BOOK_FILE);

            if (!file.exists()) {
                file.createNewFile();
                return books;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                books.add(Book.fromFileString(sc.nextLine()));
            }

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }

    public static void saveBook(Book book) {

        try {
            FileWriter fw = new FileWriter(BOOK_FILE, true);
            fw.write(book.toFileString() + "\n");
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void overwriteBooks(List<Book> books) {

        try {
            FileWriter fw = new FileWriter(BOOK_FILE, false);

            for (Book book : books) {
                fw.write(book.toFileString() + "\n");
            }

            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
