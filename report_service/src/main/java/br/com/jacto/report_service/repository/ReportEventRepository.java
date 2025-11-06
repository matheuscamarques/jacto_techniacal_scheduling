package br.com.jacto.report_service.repository;

import br.com.jacto.report_service.entity.ReportEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportEventRepository extends JpaRepository<ReportEvent, Long> {
}
