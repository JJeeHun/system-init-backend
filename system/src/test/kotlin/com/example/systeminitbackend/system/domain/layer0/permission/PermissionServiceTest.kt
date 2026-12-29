package com.example.systeminitbackend.system.domain.layer0.permission

import com.example.systeminitbackend.system.createFixture
import com.example.systeminitbackend.system.domain.common.DomainException
import com.example.systeminitbackend.system.uniqueValue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals

@SpringBootTest
@Timeout(1)
class PermissionServiceTest @Autowired constructor(
    private val permissionService: PermissionService,
) {

    @Test
    fun `최상위 권한의 경로 조각은 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val pathSegment = uniqueValue("path")
        val root = permissionService.createFixture(pathSegment = pathSegment)

        assertFailsWith<DomainException> { permissionService.createFixture(pathSegment = pathSegment) }

        permissionService.delete(root.id!!)
        assertNotEquals(root.id, permissionService.createFixture(pathSegment = pathSegment).id)
    }

    @Test
    fun `같은 상위 권한 아래 경로 조각은 중복될 수 없고 삭제 후에는 새로 등록된다`() {
        val parentId = permissionService.createFixture().id!!
        val pathSegment = uniqueValue("path")
        val child = permissionService.createFixture(parentId, pathSegment)
        val sibling = permissionService.createFixture(parentId)

        assertFailsWith<DomainException> { permissionService.createFixture(parentId, pathSegment) }
        assertFailsWith<DomainException> { permissionService.changePath(sibling.id!!, parentId, pathSegment) }

        permissionService.delete(child.id!!)
        assertNotEquals(child.id, permissionService.createFixture(parentId, pathSegment).id)
    }

    @Test
    fun `권한을 자기 하위 권한 아래로 옮길 수 없다`() {
        val root = permissionService.createFixture()
        val child = permissionService.createFixture(root.id)

        assertFailsWith<DomainException> { permissionService.changePath(root.id!!, child.id, root.pathSegment) }
    }
}
