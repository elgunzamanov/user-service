package com.bookstore.userservice.audit;

import com.bookstore.userservice.dto.common.AuditorInfo;
import jakarta.servlet.http.HttpServletRequest;
import lombok.NonNull;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component("auditAwareImpl")
public class AuditorAwareImpl implements AuditorAware<String> {
	@Override
	@NonNull
	public Optional<String> getCurrentAuditor() {
		return getAuditorInfo().map(AuditorInfo::email);
	}
	
	@NonNull
	public List<String> getCurrentAuditorRoles() {
		return getAuditorInfo()
			.map(AuditorInfo::roles)
			.orElse(Collections.emptyList());
	}
	
	private Optional<AuditorInfo> getAuditorInfo() {
		ServletRequestAttributes attributes =
			(ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
		
		if (attributes == null) return Optional.empty();
		
		HttpServletRequest request = attributes.getRequest();
		String email = request.getHeader("X-User-Email");
		if (email == null) return Optional.empty();
		
		String rolesHeader = request.getHeader("X-User-Roles");
		List<String> roles = rolesHeader != null
			? Arrays.stream(rolesHeader.split(","))
			.map(String::trim)
			.toList()
			: Collections.emptyList();
		
		return Optional.of(new AuditorInfo(email, roles));
	}
}
