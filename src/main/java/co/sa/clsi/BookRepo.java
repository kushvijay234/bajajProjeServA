package co.sa.clsi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {
	
	@Query(name = "BkName", value = "select bname from books", nativeQuery = true)
	List<String> retBoName();
	
	@Query(name = "BkAuth", value = "select bAuth from books", nativeQuery = true)
	List<String> retBoAuth();
	
	@Query(name = "BkAuth", value = "select bPub from books", nativeQuery = true)
	List<String> retBoPub();
	
	@Query(name="SoPCallAllBook",value = "CALL getAllBooks();", nativeQuery = true)
    List<Book> retAllBooks();
}
