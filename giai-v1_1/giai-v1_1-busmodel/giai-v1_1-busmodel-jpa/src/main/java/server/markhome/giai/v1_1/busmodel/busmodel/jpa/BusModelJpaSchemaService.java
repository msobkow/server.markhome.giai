// Description: Java 25 Spring JPA Service for BusModel

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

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
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;
import server.markhome.giai.v1_1.fractal.gikb.jpa.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;

/**
 *	Services for schema BusModel defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModel*Repository objects to access the data directly, bypassing normal application security for the bootstrap and login processing.
 */
@Service("busmodel11JpaSchemaService")
public class BusModelJpaSchemaService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;
	@Autowired
	private BusModelJpaScopeService scopeService;

	@Autowired
	private BusModelJpaSchemaDefService schemadefService;

	@Autowired
	private BusModelJpaSchemaRefService schemarefService;

	@Autowired
	private BusModelJpaServerMethodService servermethodService;

	@Autowired
	private BusModelJpaServerObjFuncService serverobjfuncService;

	@Autowired
	private BusModelJpaServerProcService serverprocService;

	@Autowired
	private BusModelJpaTableService tableService;

	@Autowired
	private BusModelJpaTweakService tweakService;

	@Autowired
	private BusModelJpaTableTweakService tabletweakService;

	@Autowired
	private BusModelJpaSchemaTweakService schematweakService;

	@Autowired
	private BusModelJpaIndexTweakService indextweakService;

	@Autowired
	private BusModelJpaValueService valueService;

	@Autowired
	private BusModelJpaAtomService atomService;

	@Autowired
	private BusModelJpaBlobDefService blobdefService;

	@Autowired
	private BusModelJpaBlobTypeService blobtypeService;

	@Autowired
	private BusModelJpaBoolDefService booldefService;

	@Autowired
	private BusModelJpaBoolTypeService booltypeService;

	@Autowired
	private BusModelJpaChainService chainService;

	@Autowired
	private BusModelJpaClearDepService cleardepService;

	@Autowired
	private BusModelJpaClearSubDep1Service clearsubdep1Service;

	@Autowired
	private BusModelJpaClearSubDep2Service clearsubdep2Service;

	@Autowired
	private BusModelJpaClearSubDep3Service clearsubdep3Service;

	@Autowired
	private BusModelJpaClearTopDepService cleartopdepService;

	@Autowired
	private BusModelJpaDateDefService datedefService;

	@Autowired
	private BusModelJpaDateTypeService datetypeService;

	@Autowired
	private BusModelJpaDelDepService deldepService;

	@Autowired
	private BusModelJpaDelSubDep1Service delsubdep1Service;

	@Autowired
	private BusModelJpaDelSubDep2Service delsubdep2Service;

	@Autowired
	private BusModelJpaDelSubDep3Service delsubdep3Service;

	@Autowired
	private BusModelJpaDelTopDepService deltopdepService;

	@Autowired
	private BusModelJpaDoubleDefService doubledefService;

	@Autowired
	private BusModelJpaDoubleTypeService doubletypeService;

	@Autowired
	private BusModelJpaEnumTagService enumtagService;

	@Autowired
	private BusModelJpaFloatDefService floatdefService;

	@Autowired
	private BusModelJpaFloatTypeService floattypeService;

	@Autowired
	private BusModelJpaIndexService indexService;

	@Autowired
	private BusModelJpaIndexColService indexcolService;

	@Autowired
	private BusModelJpaInt16DefService int16defService;

	@Autowired
	private BusModelJpaInt16TypeService int16typeService;

	@Autowired
	private BusModelJpaInt32DefService int32defService;

	@Autowired
	private BusModelJpaInt32TypeService int32typeService;

	@Autowired
	private BusModelJpaInt64DefService int64defService;

	@Autowired
	private BusModelJpaInt64TypeService int64typeService;

	@Autowired
	private BusModelJpaNmTokenDefService nmtokendefService;

	@Autowired
	private BusModelJpaNmTokenTypeService nmtokentypeService;

	@Autowired
	private BusModelJpaNmTokensDefService nmtokensdefService;

	@Autowired
	private BusModelJpaNmTokensTypeService nmtokenstypeService;

	@Autowired
	private BusModelJpaNumberDefService numberdefService;

	@Autowired
	private BusModelJpaNumberTypeService numbertypeService;

	@Autowired
	private BusModelJpaParamService paramService;

	@Autowired
	private BusModelJpaPopDepService popdepService;

	@Autowired
	private BusModelJpaPopSubDep1Service popsubdep1Service;

	@Autowired
	private BusModelJpaPopSubDep2Service popsubdep2Service;

	@Autowired
	private BusModelJpaPopSubDep3Service popsubdep3Service;

	@Autowired
	private BusModelJpaPopTopDepService poptopdepService;

	@Autowired
	private BusModelJpaRelationService relationService;

	@Autowired
	private BusModelJpaRelationColService relationcolService;

	@Autowired
	private BusModelJpaServerListFuncService serverlistfuncService;

	@Autowired
	private BusModelJpaDbKeyHash128DefService dbkeyhash128defService;

	@Autowired
	private BusModelJpaDbKeyHash128ColService dbkeyhash128colService;

	@Autowired
	private BusModelJpaDbKeyHash128TypeService dbkeyhash128typeService;

	@Autowired
	private BusModelJpaDbKeyHash128GenService dbkeyhash128genService;

	@Autowired
	private BusModelJpaDbKeyHash160DefService dbkeyhash160defService;

	@Autowired
	private BusModelJpaDbKeyHash160ColService dbkeyhash160colService;

	@Autowired
	private BusModelJpaDbKeyHash160TypeService dbkeyhash160typeService;

	@Autowired
	private BusModelJpaDbKeyHash160GenService dbkeyhash160genService;

	@Autowired
	private BusModelJpaDbKeyHash224DefService dbkeyhash224defService;

	@Autowired
	private BusModelJpaDbKeyHash224ColService dbkeyhash224colService;

	@Autowired
	private BusModelJpaDbKeyHash224TypeService dbkeyhash224typeService;

	@Autowired
	private BusModelJpaDbKeyHash224GenService dbkeyhash224genService;

	@Autowired
	private BusModelJpaDbKeyHash256DefService dbkeyhash256defService;

	@Autowired
	private BusModelJpaDbKeyHash256ColService dbkeyhash256colService;

	@Autowired
	private BusModelJpaDbKeyHash256TypeService dbkeyhash256typeService;

	@Autowired
	private BusModelJpaDbKeyHash256GenService dbkeyhash256genService;

	@Autowired
	private BusModelJpaDbKeyHash384DefService dbkeyhash384defService;

	@Autowired
	private BusModelJpaDbKeyHash384ColService dbkeyhash384colService;

	@Autowired
	private BusModelJpaDbKeyHash384TypeService dbkeyhash384typeService;

	@Autowired
	private BusModelJpaDbKeyHash384GenService dbkeyhash384genService;

	@Autowired
	private BusModelJpaDbKeyHash512DefService dbkeyhash512defService;

	@Autowired
	private BusModelJpaDbKeyHash512ColService dbkeyhash512colService;

	@Autowired
	private BusModelJpaDbKeyHash512TypeService dbkeyhash512typeService;

	@Autowired
	private BusModelJpaDbKeyHash512GenService dbkeyhash512genService;

	@Autowired
	private BusModelJpaStringDefService stringdefService;

	@Autowired
	private BusModelJpaStringTypeService stringtypeService;

	@Autowired
	private BusModelJpaTZDateDefService tzdatedefService;

	@Autowired
	private BusModelJpaTZDateTypeService tzdatetypeService;

	@Autowired
	private BusModelJpaTZTimeDefService tztimedefService;

	@Autowired
	private BusModelJpaTZTimeTypeService tztimetypeService;

	@Autowired
	private BusModelJpaTZTimestampDefService tztimestampdefService;

	@Autowired
	private BusModelJpaTZTimestampTypeService tztimestamptypeService;

	@Autowired
	private BusModelJpaTableColService tablecolService;

	@Autowired
	private BusModelJpaTextDefService textdefService;

	@Autowired
	private BusModelJpaTextTypeService texttypeService;

	@Autowired
	private BusModelJpaTimeDefService timedefService;

	@Autowired
	private BusModelJpaTimeTypeService timetypeService;

	@Autowired
	private BusModelJpaTimestampDefService timestampdefService;

	@Autowired
	private BusModelJpaTimestampTypeService timestamptypeService;

	@Autowired
	private BusModelJpaTokenDefService tokendefService;

	@Autowired
	private BusModelJpaTokenTypeService tokentypeService;

	@Autowired
	private BusModelJpaUInt16DefService uint16defService;

	@Autowired
	private BusModelJpaUInt16TypeService uint16typeService;

	@Autowired
	private BusModelJpaUInt32DefService uint32defService;

	@Autowired
	private BusModelJpaUInt32TypeService uint32typeService;

	@Autowired
	private BusModelJpaUInt64DefService uint64defService;

	@Autowired
	private BusModelJpaUInt64TypeService uint64typeService;

	@Autowired
	private BusModelJpaUuidDefService uuiddefService;

	@Autowired
	private BusModelJpaUuid6DefService uuid6defService;

	@Autowired
	private BusModelJpaUuidTypeService uuidtypeService;

	@Autowired
	private BusModelJpaUuid6TypeService uuid6typeService;

	@Autowired
	private BusModelJpaBlobColService blobcolService;

	@Autowired
	private BusModelJpaBoolColService boolcolService;

	@Autowired
	private BusModelJpaDateColService datecolService;

	@Autowired
	private BusModelJpaDoubleColService doublecolService;

	@Autowired
	private BusModelJpaEnumDefService enumdefService;

	@Autowired
	private BusModelJpaEnumTypeService enumtypeService;

	@Autowired
	private BusModelJpaFloatColService floatcolService;

	@Autowired
	private BusModelJpaId16GenService id16genService;

	@Autowired
	private BusModelJpaId32GenService id32genService;

	@Autowired
	private BusModelJpaId64GenService id64genService;

	@Autowired
	private BusModelJpaInt16ColService int16colService;

	@Autowired
	private BusModelJpaInt32ColService int32colService;

	@Autowired
	private BusModelJpaInt64ColService int64colService;

	@Autowired
	private BusModelJpaNmTokenColService nmtokencolService;

	@Autowired
	private BusModelJpaNmTokensColService nmtokenscolService;

	@Autowired
	private BusModelJpaNumberColService numbercolService;

	@Autowired
	private BusModelJpaStringColService stringcolService;

	@Autowired
	private BusModelJpaTZDateColService tzdatecolService;

	@Autowired
	private BusModelJpaTZTimeColService tztimecolService;

	@Autowired
	private BusModelJpaTZTimestampColService tztimestampcolService;

	@Autowired
	private BusModelJpaTextColService textcolService;

	@Autowired
	private BusModelJpaTimeColService timecolService;

	@Autowired
	private BusModelJpaTimestampColService timestampcolService;

	@Autowired
	private BusModelJpaTokenColService tokencolService;

	@Autowired
	private BusModelJpaUInt16ColService uint16colService;

	@Autowired
	private BusModelJpaUInt32ColService uint32colService;

	@Autowired
	private BusModelJpaUInt64ColService uint64colService;

	@Autowired
	private BusModelJpaUuidColService uuidcolService;

	@Autowired
	private BusModelJpaUuid6ColService uuid6colService;

	@Autowired
	private BusModelJpaUuidGenService uuidgenService;

	@Autowired
	private BusModelJpaUuid6GenService uuid6genService;

	@Autowired
	private BusModelJpaRoleDefService roledefService;

	@Autowired
	private BusModelJpaSchemaRoleService schemaroleService;


	@Transactional(propagation = Propagation.MANDATORY, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void bootstrapSchema(SecurePubTableData tableData[]) {
		ISecureSchema.getBackingSecure().bootstrapSchema(tableData);
	}

	@Transactional(propagation = Propagation.MANDATORY, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void bootstrapAllTablesSecurity(SecurePubTableData tableData[]) {
		bootstrapAllTablesSecurity(ISecureSchema.getSysClusterId(), ISecureSchema.getSysTenantId(), tableData);
	}

	@Transactional(propagation = Propagation.MANDATORY, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void bootstrapAllTablesSecurity(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, SecurePubTableData tableData[]) {
		ISecureSchema.getBackingSecure().bootstrapAllTablesSecurity(clusterId, tenantId, tableData);
	}


		// Customized schematweak [Secure::BusModel].JpaSchemaServiceCustomServices
}
