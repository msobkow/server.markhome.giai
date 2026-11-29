
// Description: Spring JPA tests for InterNet for the JpaTest program

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodeljpatest.spring;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

@Service("JpaTestInterNet")
public class InterNetJpaTestTestSchema {
    
    @Autowired
    @Qualifier("internet11EntityManagerFactory")
    private LocalContainerEntityManagerFactoryBean interNet11EntityManagerFactory;
	@Autowired
	private InterNetJpaLicenseService interNetLicenseService;

	@Autowired
	private InterNetJpaMajorVersionService interNetMajorVersionService;

	@Autowired
	private InterNetJpaMimeTypeService interNetMimeTypeService;

	@Autowired
	private InterNetJpaMinorVersionService interNetMinorVersionService;

	@Autowired
	private InterNetJpaSubProjectService interNetSubProjectService;

	@Autowired
	private InterNetJpaTldService interNetTldService;

	@Autowired
	private InterNetJpaTopDomainService interNetTopDomainService;

	@Autowired
	private InterNetJpaTopProjectService interNetTopProjectService;

	@Autowired
	private InterNetJpaURLProtocolService interNetURLProtocolService;

    @Transactional(propagation = Propagation.REQUIRES_NEW, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    // @PersistenceContext(unitName = "InterNet11PU")
    public String performTests(EntityManager em) {
		StringBuffer messages = new StringBuffer("Starting InterNet tests...\n");
		List<?> licenseResults = interNetLicenseService.findAll();
		if (licenseResults == null) {
			messages.append("Erroneously retrieved null for InterNetLicenseService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + licenseResults.size() + " entities from InterNet.License\n");
		}

		List<?> majorVersionResults = interNetMajorVersionService.findAll();
		if (majorVersionResults == null) {
			messages.append("Erroneously retrieved null for InterNetMajorVersionService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + majorVersionResults.size() + " entities from InterNet.MajorVersion\n");
		}

		List<?> mimeTypeResults = interNetMimeTypeService.findAll();
		if (mimeTypeResults == null) {
			messages.append("Erroneously retrieved null for InterNetMimeTypeService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + mimeTypeResults.size() + " entities from InterNet.MimeType\n");
		}

		List<?> minorVersionResults = interNetMinorVersionService.findAll();
		if (minorVersionResults == null) {
			messages.append("Erroneously retrieved null for InterNetMinorVersionService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + minorVersionResults.size() + " entities from InterNet.MinorVersion\n");
		}

		List<?> subProjectResults = interNetSubProjectService.findAll();
		if (subProjectResults == null) {
			messages.append("Erroneously retrieved null for InterNetSubProjectService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + subProjectResults.size() + " entities from InterNet.SubProject\n");
		}

		List<?> tldResults = interNetTldService.findAll();
		if (tldResults == null) {
			messages.append("Erroneously retrieved null for InterNetTldService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + tldResults.size() + " entities from InterNet.Tld\n");
		}

		List<?> topDomainResults = interNetTopDomainService.findAll();
		if (topDomainResults == null) {
			messages.append("Erroneously retrieved null for InterNetTopDomainService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + topDomainResults.size() + " entities from InterNet.TopDomain\n");
		}

		List<?> topProjectResults = interNetTopProjectService.findAll();
		if (topProjectResults == null) {
			messages.append("Erroneously retrieved null for InterNetTopProjectService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + topProjectResults.size() + " entities from InterNet.TopProject\n");
		}

		List<?> uRLProtocolResults = interNetURLProtocolService.findAll();
		if (uRLProtocolResults == null) {
			messages.append("Erroneously retrieved null for InterNetURLProtocolService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + uRLProtocolResults.size() + " entities from InterNet.URLProtocol\n");
		}

		messages.append("InterNet tests complete\n");
		return( messages.toString() );
	}
}
