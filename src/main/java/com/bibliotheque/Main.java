package com.bibliotheque;

import com.bibliotheque.dao.BookDao;
import com.bibliotheque.dao.CategoryDao;
import com.bibliotheque.dao.LoanDao;
import com.bibliotheque.dao.MemberDao;
import com.bibliotheque.entity.*;
import com.bibliotheque.utils.HibernateUtil;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        try {
            CategoryDao categoryDao = new CategoryDao();
            BookDao bookDao = new BookDao();
            MemberDao memberDao = new MemberDao();
            LoanDao loanDao = new LoanDao();

            // Suffixe unique : on peut relancer le Main sans erreur de doublon
         /*   long n = System.currentTimeMillis() % 1_000_000;

            // 1. Catégories
            Category info = new Category("Informatique " + n, "Programmation et bases de données");
            Category roman = new Category("Roman " + n, "Littérature");
            categoryDao.persist(info);
            categoryDao.persist(roman);
            System.out.println("Catégories créées : " + info.getId() + ", " + roman.getId());

            // 2. Livres
            Book java = new Book("Java Avancé", "Auteur A", "J-" + n, info);
            Book sql = new Book("SQL Server", "Auteur B", "S-" + n, info);
            Book novel = new Book("La Boîte à merveilles", "Ahmed Sefrioui", "R-" + n, roman);
            bookDao.persist(java);
            bookDao.persist(sql);
            bookDao.persist(novel);
            System.out.println("Livres créés : " + java.getId() + ", " + sql.getId() + ", " + novel.getId());

            // 3. Membres (adhérent, bibliothécaire, administrateur)
            Member ahmed = new Member("Ahmed Bennani", "ahmed" + n + "@mail.com", "0600000001", "pass123", Role.MEMBER);
            Member biblio = new Member("Sara Biblio", "biblio" + n + "@mail.com", "0600000002", "pass123", Role.LIBRARIAN);
            Member admin = new Member("Admin", "admin" + n + "@mail.com", "0600000003", "admin123", Role.ADMIN);
            memberDao.persist(ahmed);
            memberDao.persist(biblio);
            memberDao.persist(admin);
            System.out.println("Membres créés : " + ahmed.getId() + ", " + biblio.getId() + ", " + admin.getId());

            // 4. Un prêt (le livre devient non disponible)
            java.setAvailable(false);
            Loan loan = new Loan(ahmed, java, LocalDate.now(), LocalDate.now().plusDays(14));
            loanDao.persistWithBook(loan);
            System.out.println("Prêt créé : " + loan.getId() + ", à rendre le " + loan.getDueDate());

            // 5. Vérification
            System.out.println("\nTotal catégories : " + categoryDao.count());
            System.out.println("Total livres : " + bookDao.count());
            System.out.println("Total membres : " + memberDao.count());
            System.out.println("Total prêts : " + loanDao.count());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }*/

       //Test :

           /* Optional<Member> ad = memberDao.find(2L);
            Member ad1 = ad.get();
            Long nbr = loanDao.countActiveByMember(ad1);
            System.out.println("Nombre total est : "+nbr);
            */
            //Double totale = loanDao.getTotalLateFees();
            //System.out.println("Le total est : "+totale);
            Optional<Category> c = categoryDao.find(1L);
            Category c1 = c.get();
            Book b = new Book("test","test1","1213313",c1);
            bookDao.persist(b);
            

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }

    }
}