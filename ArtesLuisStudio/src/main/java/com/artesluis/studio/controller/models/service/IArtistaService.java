package com.artesluis.studio.models.service;

import java.util.List;
import com.artesluis.studio.models.entity.Artista;

public interface IArtistaService {
    public List<Artista> findAll();
    public void save(Artista artista);
    public Artista findOne(Long id);
    public void delete(Long id);
}