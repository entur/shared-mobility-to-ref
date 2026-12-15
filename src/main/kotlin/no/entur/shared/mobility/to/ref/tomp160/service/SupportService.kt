package no.entur.shared.mobility.to.ref.tomp160.service

import java.time.OffsetDateTime
import no.entur.shared.mobility.to.ref.tomp160.dto.SupportRequest
import no.entur.shared.mobility.to.ref.tomp160.dto.SupportStatus
import org.springframework.stereotype.Service

@Service("SupportServiceTomp160")
class SupportService {
    fun supportIdStatusGet(
        acceptLanguage: String,
        api: String,
        apiVersion: String,
        maasId: String,
        id: String,
        addressedTo: String?,
    ): List<SupportStatus> = throw NotImplementedError()

    fun supportPost(
        acceptLanguage: String,
        api: String,
        apiVersion: String,
        maasId: String,
        addressedTo: String?,
        supportRequest: SupportRequest?,
    ): SupportStatus =
        SupportStatus(
            id = supportRequest?.id,
            status = SupportStatus.Status.PROCESSING,
            comment = "comment",
            time = OffsetDateTime.now(),
            priority = SupportStatus.Priority.QUESTION,
            contactInformationEndUser = "test.testesen@entur.org",
        )
}
