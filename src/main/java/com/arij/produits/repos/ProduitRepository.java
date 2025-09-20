package com.arij.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arij.produits.entities.Produits;

public interface ProduitRepository extends JpaRepository<Produits,Long> {

}
