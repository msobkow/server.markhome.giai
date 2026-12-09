// Description: Java 25 JPA implementation of a InterNet factory service.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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
