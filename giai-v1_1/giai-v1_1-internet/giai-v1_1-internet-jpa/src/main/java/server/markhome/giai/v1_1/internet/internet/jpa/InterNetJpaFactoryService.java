// Description: Java 25 JPA implementation of a InterNet factory service.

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

package server.markhome.giai.v1_1.internet.internet.jpa;

import java.io.Serializable;
import java.math.*;
import java.net.InetAddress;
import java.time.*;	
import java.util.*;
import jakarta.persistence.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internet.*;

/**
 *	JPA Factory Services for schema InterNet as specified by IInterNetFactory.
 */
@Service("internet11JpaFactoryService")
public class InterNetJpaFactoryService
	implements IInterNetFactory
{

	@Autowired
	@Qualifier("internet11JpaLicenseFactoryService")
	protected InterNetJpaLicenseFactoryService licenseFactoryService;

	@Autowired
	@Qualifier("internet11JpaMajorVersionFactoryService")
	protected InterNetJpaMajorVersionFactoryService majorversionFactoryService;

	@Autowired
	@Qualifier("internet11JpaMimeTypeFactoryService")
	protected InterNetJpaMimeTypeFactoryService mimetypeFactoryService;

	@Autowired
	@Qualifier("internet11JpaMinorVersionFactoryService")
	protected InterNetJpaMinorVersionFactoryService minorversionFactoryService;

	@Autowired
	@Qualifier("internet11JpaSubProjectFactoryService")
	protected InterNetJpaSubProjectFactoryService subprojectFactoryService;

	@Autowired
	@Qualifier("internet11JpaTldFactoryService")
	protected InterNetJpaTldFactoryService tldFactoryService;

	@Autowired
	@Qualifier("internet11JpaTopDomainFactoryService")
	protected InterNetJpaTopDomainFactoryService topdomainFactoryService;

	@Autowired
	@Qualifier("internet11JpaTopProjectFactoryService")
	protected InterNetJpaTopProjectFactoryService topprojectFactoryService;

	@Autowired
	@Qualifier("internet11JpaURLProtocolFactoryService")
	protected InterNetJpaURLProtocolFactoryService urlprotocolFactoryService;


	public InterNetJpaFactoryService() { }

	@Override
	public IInterNetLicenseFactory getFactoryLicense() {
		return(licenseFactoryService);
	}

	public InterNetJpaLicenseFactoryService getLicenseFactoryService() {
		return(licenseFactoryService);
	}

	@Override
	public IInterNetMajorVersionFactory getFactoryMajorVersion() {
		return(majorversionFactoryService);
	}

	public InterNetJpaMajorVersionFactoryService getMajorVersionFactoryService() {
		return(majorversionFactoryService);
	}

	@Override
	public IInterNetMimeTypeFactory getFactoryMimeType() {
		return(mimetypeFactoryService);
	}

	public InterNetJpaMimeTypeFactoryService getMimeTypeFactoryService() {
		return(mimetypeFactoryService);
	}

	@Override
	public IInterNetMinorVersionFactory getFactoryMinorVersion() {
		return(minorversionFactoryService);
	}

	public InterNetJpaMinorVersionFactoryService getMinorVersionFactoryService() {
		return(minorversionFactoryService);
	}

	@Override
	public IInterNetSubProjectFactory getFactorySubProject() {
		return(subprojectFactoryService);
	}

	public InterNetJpaSubProjectFactoryService getSubProjectFactoryService() {
		return(subprojectFactoryService);
	}

	@Override
	public IInterNetTldFactory getFactoryTld() {
		return(tldFactoryService);
	}

	public InterNetJpaTldFactoryService getTldFactoryService() {
		return(tldFactoryService);
	}

	@Override
	public IInterNetTopDomainFactory getFactoryTopDomain() {
		return(topdomainFactoryService);
	}

	public InterNetJpaTopDomainFactoryService getTopDomainFactoryService() {
		return(topdomainFactoryService);
	}

	@Override
	public IInterNetTopProjectFactory getFactoryTopProject() {
		return(topprojectFactoryService);
	}

	public InterNetJpaTopProjectFactoryService getTopProjectFactoryService() {
		return(topprojectFactoryService);
	}

	@Override
	public IInterNetURLProtocolFactory getFactoryURLProtocol() {
		return(urlprotocolFactoryService);
	}

	public InterNetJpaURLProtocolFactoryService getURLProtocolFactoryService() {
		return(urlprotocolFactoryService);
	}

}
