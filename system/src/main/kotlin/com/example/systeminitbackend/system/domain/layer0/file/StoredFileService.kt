package com.example.systeminitbackend.system.domain.layer0.file

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class StoredFileService(
    private val storedFileRepository: StoredFileRepository,
) {

    @Transactional
    fun register(originalName: String, storedPath: String, contentType: String, size: Long): StoredFile {
        val storedFile = StoredFile(
            originalName = originalName,
            storedPath = storedPath,
            contentType = contentType,
            size = size,
        )
        return storedFileRepository.save(storedFile)
    }

    fun getById(id: Long): StoredFile =
        storedFileRepository.findById(id) ?: throw NoSuchElementException("system.storedFile.notFound")

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
