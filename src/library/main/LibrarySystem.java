package library.main;

import library.model.Book;
import library.model.Member;

import java.util.ArrayList;

public class LibrarySystem {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public LibrarySystem() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Buku berhasil ditambahkan: " + book);
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Anggota berhasil ditambahkan: " + member);
    }

    public void displayBooks() {
        System.out.println("\nDaftar Buku:");
        for (Book book : books) {
            System.out.println("- " + book);
        }
    }

    public void displayMembers() {
        System.out.println("\nDaftar Anggota:");
        for (Member member : members) {
            System.out.println("- " + member);
        }
    }

    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();

        // Menambahkan buku
        system.addBook(new Book("Laskar Pelangi", "Andrea Hirata", 2005));
        system.addBook(new Book("Bumi", "Tere Liye", 2014));

        // Menambahkan anggota
        system.addMember(new Member("Ayu Lestari", "M001"));
        system.addMember(new Member("Rizky Pratama", "M002"));

        // Menampilkan daftar
        system.displayBooks();
        system.displayMembers();
    }
}
