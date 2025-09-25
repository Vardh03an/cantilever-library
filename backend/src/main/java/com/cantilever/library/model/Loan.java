package com.cantilever.library.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Loan {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne private Book book;
  @ManyToOne private Member member;
  private LocalDate loanDate = LocalDate.now();
  private LocalDate returnDate;
}
