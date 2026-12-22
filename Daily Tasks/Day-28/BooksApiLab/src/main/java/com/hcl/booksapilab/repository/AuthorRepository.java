
package com.hcl.booksapilab.repository;

import com.hcl.booksapilab.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
