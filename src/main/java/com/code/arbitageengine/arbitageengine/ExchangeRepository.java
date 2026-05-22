package com.code.arbitageengine.arbitageengine;
//this is the librarian file

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository//this is what controlls the connection between java and SQL Database
public interface ExchangeRepository extends JpaRepository<ExchangeRate, Long>  {
    //passing ExchangeRate entity tells the repository that that is the entity which we want to crete a table from
    //therefore all of the variables are derived from class Exchange rate, and if we want to search for a row,
    //passing long is telling repository to search for a LONG for an id
}
