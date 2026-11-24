// Description: Java 25 buffer implementation of a InterNet factory service.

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

package server.markhome.giai.v1_1.internet.internet.buff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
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


	public BusModelBuffFactoryService() { }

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
