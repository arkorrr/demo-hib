package mygroup.myfirsthibernet.demohib.ModelsDao;

import mygroup.myfirsthibernet.demohib.Models.Book;
import mygroup.myfirsthibernet.demohib.Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BookDao
{
    public void save(Book book)
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            tx = session.beginTransaction();
            session.persist(book);
            tx.commit();
        }
    }

    public List<Book> getAll()
    {
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            return session.createQuery("from Book", Book.class).list();
        }
    }

    public void delete(Long id)
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            tx = session.beginTransaction();
            Book book = session.get(Book.class, id);
            if (book != null) {
                session.remove(book);
            }
            tx.commit();
        }
    }

    public void update(Book updatedBook)
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession())
        {
            tx = session.beginTransaction();
            session.merge(updatedBook);
            tx.commit();
        }
    }
}
