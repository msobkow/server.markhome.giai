
// Description: Spring JPA tests for InterNet for the JpaTest program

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

package server.markhome.giai.v1_1.internet.internetjpatest.spring;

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
