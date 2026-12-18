package com.applestoree.whatsapp

import com.applestoree.whatsapp.data.BackendSecurityGateException
import com.applestoree.whatsapp.data.Direction
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class RepositoryContractTest {
    @Test
    fun messageDirectionHasStableInboundAndOutboundValues() {
        assertEquals("INBOUND", Direction.INBOUND.name)
        assertEquals("OUTBOUND", Direction.OUTBOUND.name)
    }

    @Test
    fun securityGateExplainsWhyBackendIsDisabled() {
        val error = assertThrows(BackendSecurityGateException::class.java) {
            throw BackendSecurityGateException()
        }
        assert(error.message!!.contains("security remediation"))
    }
}
