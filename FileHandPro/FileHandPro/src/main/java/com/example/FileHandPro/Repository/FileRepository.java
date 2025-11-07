package com.example.FileHandPro.Repository;

import com.example.FileHandPro.Entity.FileMetaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<FileMetaEntity,Integer> {
}
