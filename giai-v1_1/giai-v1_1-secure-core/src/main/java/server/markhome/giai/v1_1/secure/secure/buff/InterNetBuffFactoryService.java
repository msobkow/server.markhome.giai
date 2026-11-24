// Description: Java 25 buffer implementation of a InterNet factory service.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secure.buff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

@Service("internet11BuffFactoryService")
public class InterNetBuffFactoryService
	implements IInterNetFactory
{

	@Autowired
	@Qualifier("internet11BuffLicenseFactoryService")
	protected InterNetBuffLicenseFactoryService licenseFactoryService;

	@Autowired
	@Qualifier("internet11BuffMajorVersionFactoryService")
	protected InterNetBuffMajorVersionFactoryService majorversionFactoryService;

	@Autowired
	@Qualifier("internet11BuffMimeTypeFactoryService")
	protected InterNetBuffMimeTypeFactoryService mimetypeFactoryService;

	@Autowired
	@Qualifier("internet11BuffMinorVersionFactoryService")
	protected InterNetBuffMinorVersionFactoryService minorversionFactoryService;

	@Autowired
	@Qualifier("internet11BuffSubProjectFactoryService")
	protected InterNetBuffSubProjectFactoryService subprojectFactoryService;

	@Autowired
	@Qualifier("internet11BuffTldFactoryService")
	protected InterNetBuffTldFactoryService tldFactoryService;

	@Autowired
	@Qualifier("internet11BuffTopDomainFactoryService")
	protected InterNetBuffTopDomainFactoryService topdomainFactoryService;

	@Autowired
	@Qualifier("internet11BuffTopProjectFactoryService")
	protected InterNetBuffTopProjectFactoryService topprojectFactoryService;

	@Autowired
	@Qualifier("internet11BuffURLProtocolFactoryService")
	protected InterNetBuffURLProtocolFactoryService urlprotocolFactoryService;


	public InterNetBuffFactoryService() { }

	@Override
	public IInterNetLicenseFactory getFactoryLicense() {
		return(licenseFactoryService);
	}

	public InterNetBuffLicenseFactoryService getLicenseFactoryService() {
		return(licenseFactoryService);
	}

	@Override
	public IInterNetMajorVersionFactory getFactoryMajorVersion() {
		return(majorversionFactoryService);
	}

	public InterNetBuffMajorVersionFactoryService getMajorVersionFactoryService() {
		return(majorversionFactoryService);
	}

	@Override
	public IInterNetMimeTypeFactory getFactoryMimeType() {
		return(mimetypeFactoryService);
	}

	public InterNetBuffMimeTypeFactoryService getMimeTypeFactoryService() {
		return(mimetypeFactoryService);
	}

	@Override
	public IInterNetMinorVersionFactory getFactoryMinorVersion() {
		return(minorversionFactoryService);
	}

	public InterNetBuffMinorVersionFactoryService getMinorVersionFactoryService() {
		return(minorversionFactoryService);
	}

	@Override
	public IInterNetSubProjectFactory getFactorySubProject() {
		return(subprojectFactoryService);
	}

	public InterNetBuffSubProjectFactoryService getSubProjectFactoryService() {
		return(subprojectFactoryService);
	}

	@Override
	public IInterNetTldFactory getFactoryTld() {
		return(tldFactoryService);
	}

	public InterNetBuffTldFactoryService getTldFactoryService() {
		return(tldFactoryService);
	}

	@Override
	public IInterNetTopDomainFactory getFactoryTopDomain() {
		return(topdomainFactoryService);
	}

	public InterNetBuffTopDomainFactoryService getTopDomainFactoryService() {
		return(topdomainFactoryService);
	}

	@Override
	public IInterNetTopProjectFactory getFactoryTopProject() {
		return(topprojectFactoryService);
	}

	public InterNetBuffTopProjectFactoryService getTopProjectFactoryService() {
		return(topprojectFactoryService);
	}

	@Override
	public IInterNetURLProtocolFactory getFactoryURLProtocol() {
		return(urlprotocolFactoryService);
	}

	public InterNetBuffURLProtocolFactoryService getURLProtocolFactoryService() {
		return(urlprotocolFactoryService);
	}

}
