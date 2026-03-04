package com.dtex.maintenancemanager.security.filters;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.dtex.maintenancemanager.constants.RoleEnum;
import com.dtex.maintenancemanager.repositories.TenantRepository;
import com.dtex.maintenancemanager.security.config.TenantContext;
import com.dtex.maintenancemanager.security.services.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class TenantFilter extends OncePerRequestFilter {
	@Autowired
	private TenantRepository tenantRepo;
	@Autowired
	private JwtService jwtService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		try {
			String token = authHeader.substring(7); // Remove "Bearer " from string
			final UUID tenantId = jwtService.extractTenantId(token);
			final List<String> userRoles = jwtService.extractUserRoles(token);

			final boolean tenantExists = tenantRepo.existsById(tenantId);

			// TODO: global admin config
			if (userRoles.contains(RoleEnum.ADMIN.name()))
				TenantContext.setTenantId(TenantContext.getDefaultTenantId());
			else if (tenantExists)
				TenantContext.setTenantId(tenantId);

		} catch (Exception e) {
			log.error("Could not set tenant context: {}", e);
		}

		try {
			log.info("Tenant set to '{}'", TenantContext.getTenantId());
			filterChain.doFilter(request, response);
		} finally {
			TenantContext.clear();
		}
	}
}
