package com.Files.FIlesPro.Repository;

import com.Files.FIlesPro.Entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<FileEntity,Integer> {
}
