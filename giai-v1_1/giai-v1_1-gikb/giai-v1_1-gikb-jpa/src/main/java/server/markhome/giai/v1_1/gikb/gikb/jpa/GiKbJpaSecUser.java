// Description: Java 25 JPA implementation of a SecUser entity definition object.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikb.*;

@Entity
@Table(
	name = "SecUser", schema = "GiKb11",
	indexes = {
		@Index(name = "SecUserIdIdx", columnList = "SecUserId", unique = true),
		@Index(name = "SecUserLoginIdx", columnList = "login_id", unique = true),
		@Index(name = "SecUserUEMailConfirmIdx", columnList = "em_confuuid", unique = false),
		@Index(name = "SecUserPasswordResetIdx", columnList = "pwdrstuuid", unique = false),
		@Index(name = "SecUserDefDevIdx", columnList = "DefDevUserId, DefDevName", unique = false),
		@Index(name = "SecUserDefDevIdxDefDev", columnList = "DefDevUserIdDefDev, DefDevNameDefDev", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@NamedQuery(name="giKb11SecUser.countSysSecurityPermsByLoginId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalChildrenMembByGrp mb0 join mb0.requiredParentUser pu0 where sg0.requiredName = :parmPermName and pu0.requiredLoginId = :parmLoginId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalChildrenMembByGrp mb1 join mb1.requiredParentUser pu1 where sg1.requiredName = :parmPermName and pu1.requiredLoginId = :parmLoginId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2b.optionalChildrenMembByGrp mb2 join mb2.requiredParentUser pu2 where sg2.requiredName = :parmPermName and pu2.requiredLoginId = :parmLoginId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalChildrenMembByGrp mb3 join mb3.requiredParentUser pu3 where sg3.requiredName = :parmPermName and pu3.requiredLoginId = :parmLoginId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4 where sg4.requiredName = :parmPermName and pu4.requiredLoginId = :parmLoginId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 where sg5.requiredName = :parmPermName and pu5.requiredLoginId = :parmLoginId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalChildrenMembByGrp mb6 join mb6.requiredParentUser pu6 where sg6.requiredName = :parmPermName and pu6.requiredLoginId = :parmLoginId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalChildrenMembByGrp mb7 join mb7.requiredParentUser pu7 where sg7.requiredName = :parmPermName and pu7.requiredLoginId = :parmLoginId)")
@NamedQuery(name="giKb11SecUser.countSysSecurityPermsByUserId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalChildrenMembByGrp mb0 join mb0.requiredParentUser pu0 where sg0.requiredName = :parmPermName and pu0.requiredSecUserId = :parmUserId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalChildrenMembByGrp mb1 join mb1.requiredParentUser pu1 where sg1.requiredName = :parmPermName and pu1.requiredSecUserId = :parmUserId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2b.optionalChildrenMembByGrp mb2 join mb2.requiredParentUser pu2 where sg2.requiredName = :parmPermName and pu2.requiredSecUserId = :parmUserId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalChildrenMembByGrp mb3 join mb3.requiredParentUser pu3 where sg3.requiredName = :parmPermName and pu3.requiredSecUserId = :parmUserId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4 where sg4.requiredName = :parmPermName and pu4.requiredSecUserId = :parmUserId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 where sg5.requiredName = :parmPermName and pu5.requiredSecUserId = :parmUserId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalChildrenMembByGrp mb6 join mb6.requiredParentUser pu6 where sg6.requiredName = :parmPermName and pu6.requiredSecUserId = :parmUserId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalChildrenMembByGrp mb7 join mb7.requiredParentUser pu7 where sg7.requiredName = :parmPermName and pu7.requiredSecUserId = :parmUserId)")
@NamedQuery(name="giKb11SecUser.countClusSecurityPermsByLoginId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalComponentsImplClusGrp cg0 join cg0.optionalChildrenMembByGrp mb0 join cg0.requiredOwnerCluster cl0 join mb0.requiredParentUser pu0 where sg0.requiredName = :parmPermName and pu0.requiredLoginId = :parmLoginId and cl0.requiredId = :parmClusterId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalComponentsImplClusGrp cg1 join cg1.optionalChildrenMembByGrp mb1 join cg1.requiredOwnerCluster cl1 join mb1.requiredParentUser pu1 where sg1.requiredName = :parmPermName and pu1.requiredLoginId = :parmLoginId and cl1.requiredId = :parmClusterId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2b.optionalComponentsImplClusGrp cg2 join cg2.optionalChildrenMembByGrp mb2 join cg2.requiredOwnerCluster cl2  join mb2.requiredParentUser pu2 where sg2.requiredName = :parmPermName and pu2.requiredLoginId = :parmLoginId and cl2.requiredId = :parmClusterId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalComponentsImplClusGrp cg3 join cg3.optionalChildrenMembByGrp mb3 join cg3.requiredOwnerCluster cl3  join mb3.requiredParentUser pu3 where sg3.requiredName = :parmPermName and pu3.requiredLoginId = :parmLoginId and cl3.requiredId = :parmClusterId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalComponentsImplClusGrp cg4 join cg4.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4 join cg4.requiredOwnerCluster cl4 where sg4.requiredName = :parmPermName and pu4.requiredLoginId = :parmLoginId and cl4.requiredId = :parmClusterId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalComponentsImplClusGrp cg5 join cg5.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 join cg5.requiredOwnerCluster cl5 where sg5.requiredName = :parmPermName and pu5.requiredLoginId = :parmLoginId and cl5.requiredId = :parmClusterId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalComponentsImplClusGrp cg6 join cg6.optionalChildrenMembByGrp mb6 join cg6.requiredOwnerCluster cl6 join mb6.requiredParentUser pu6 where sg6.requiredName = :parmPermName and pu6.requiredLoginId = :parmLoginId and cl6.requiredId = :parmClusterId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalComponentsImplClusGrp cg7 join cg7.optionalChildrenMembByGrp mb7 join cg7.requiredOwnerCluster cl7 join mb7.requiredParentUser pu7 where sg7.requiredName = :parmPermName and pu7.requiredLoginId = :parmLoginId and cl7.requiredId = :parmClusterId)")
@NamedQuery(name="giKb11SecUser.countClusSecurityPermsByUserId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalComponentsImplClusGrp cg0 join cg0.optionalChildrenMembByGrp mb0 join cg0.requiredOwnerCluster cl0 join mb0.requiredParentUser pu0 where sg0.requiredName = :parmPermName and pu0.requiredSecUserId = :parmUserId and cl0.requiredId = :parmClusterId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalComponentsImplClusGrp cg1 join cg1.optionalChildrenMembByGrp mb1 join cg1.requiredOwnerCluster cl1 join mb1.requiredParentUser pu1 where sg1.requiredName = :parmPermName and pu1.requiredSecUserId = :parmUserId and cl1.requiredId = :parmClusterId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2b.optionalComponentsImplClusGrp cg2 join cg2.optionalChildrenMembByGrp mb2 join cg2.requiredOwnerCluster cl2  join mb2.requiredParentUser pu2 where sg2.requiredName = :parmPermName and pu2.requiredSecUserId = :parmUserId and cl2.requiredId = :parmClusterId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalComponentsImplClusGrp cg3 join cg3.optionalChildrenMembByGrp mb3 join cg3.requiredOwnerCluster cl3  join mb3.requiredParentUser pu3 where sg3.requiredName = :parmPermName and pu3.requiredSecUserId = :parmUserId and cl3.requiredId = :parmClusterId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalComponentsImplClusGrp cg4 join cg4.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4 join cg4.requiredOwnerCluster cl4 where sg4.requiredName = :parmPermName and pu4.requiredSecUserId = :parmUserId and cl4.requiredId = :parmClusterId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalComponentsImplClusGrp cg5 join cg5.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 join cg5.requiredOwnerCluster cl5 where sg5.requiredName = :parmPermName and pu5.requiredSecUserId = :parmUserId and cl5.requiredId = :parmClusterId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalComponentsImplClusGrp cg6 join cg6.optionalChildrenMembByGrp mb6 join cg6.requiredOwnerCluster cl6 join mb6.requiredParentUser pu6 where sg6.requiredName = :parmPermName and pu6.requiredSecUserId = :parmUserId and cl6.requiredId = :parmClusterId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalComponentsImplClusGrp cg7 join cg7.optionalChildrenMembByGrp mb7 join cg7.requiredOwnerCluster cl7 join mb7.requiredParentUser pu7 where sg7.requiredName = :parmPermName and pu7.requiredSecUserId = :parmUserId and cl7.requiredId = :parmClusterId)")
@NamedQuery(name="giKb11SecUser.countTentSecurityPermsByLoginId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalComponentsImplTentGrp tg0 join tg0.optionalChildrenMembByGrp mb0 join mb0.requiredParentUser pu0 join tg0.requiredOwnerTenant tn0 where sg0.requiredName = :parmPermName and pu0.requiredLoginId = :parmLoginId and tn0.requiredId = :parmTenantId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalComponentsImplTentGrp tg1 join tg1.optionalChildrenMembByGrp mb1 join mb1.requiredParentUser pu1 join tg1.requiredOwnerTenant tn1 where sg1.requiredName = :parmPermName and pu1.requiredLoginId = :parmLoginId and tn1.requiredId = :parmTenantId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2a.optionalComponentsImplTentGrp tg2 join tg2.optionalChildrenMembByGrp mb2 join mb2.requiredParentUser pu2 join tg2.requiredOwnerTenant tn2 where sg2.requiredName = :parmPermName and pu2.requiredLoginId = :parmLoginId and tn2.requiredId = :parmTenantId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalComponentsImplTentGrp tg3 join tg3.optionalChildrenMembByGrp mb3 join mb3.requiredParentUser pu3 join tg3.requiredOwnerTenant tn3 where sg3.requiredName = :parmPermName and pu3.requiredLoginId = :parmLoginId and tn3.requiredId = :parmTenantId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalComponentsImplTentGrp tg4 join tg4.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4  join tg4.requiredOwnerTenant tn4 where sg4.requiredName = :parmPermName and pu4.requiredLoginId = :parmLoginId and tn4.requiredId = :parmTenantId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalComponentsImplTentGrp tg5 join tg5.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 join tg5.requiredOwnerTenant tn5 where sg5.requiredName = :parmPermName and pu5.requiredLoginId = :parmLoginId and tn5.requiredId = :parmTenantId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalComponentsImplTentGrp tg6 join tg6.optionalChildrenMembByGrp mb6 join mb6.requiredParentUser pu6 join tg6.requiredOwnerTenant tn6 where sg6.requiredName = :parmPermName and pu6.requiredLoginId = :parmLoginId and tn6.requiredId = :parmTenantId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalComponentsImplTentGrp tg7 join tg7.optionalChildrenMembByGrp mb7 join mb7.requiredParentUser pu7 join tg7.requiredOwnerTenant tn7 where sg7.requiredName = :parmPermName and pu7.requiredLoginId = :parmLoginId and tn7.requiredId = :parmTenantId)")
@NamedQuery(name="giKb11SecUser.countTentSecurityPermsByUserId",
	query="select count(*) from ("
		+ "select sg0.requiredName as requiredName from GiKbJpaSecSysGrp sg0 join sg0.optionalComponentsImplTentGrp tg0 join tg0.optionalChildrenMembByGrp mb0 join mb0.requiredParentUser pu0 join tg0.requiredOwnerTenant tn0 where sg0.requiredName = :parmPermName and pu0.requiredSecUserId = :parmUserId and tn0.requiredId = :parmTenantId"
		+ " union select sg1.requiredName as requiredName from GiKbJpaSecSysGrp sg1 join sg1.optionalComponentsIncByGrp ig1 join ig1.requiredParentSubGroup sg1a join sg1a.optionalComponentsImplTentGrp tg1 join tg1.optionalChildrenMembByGrp mb1 join mb1.requiredParentUser pu1 join tg1.requiredOwnerTenant tn1 where sg1.requiredName = :parmPermName and pu1.requiredSecUserId = :parmUserId and tn1.requiredId = :parmTenantId"
		+ " union select sg2.requiredName as requiredName from GiKbJpaSecSysGrp sg2 join sg2.optionalComponentsIncByGrp ig2 join ig2.requiredParentSubGroup sg2a join sg2a.optionalComponentsIncByGrp ig2a join ig2a.requiredParentSubGroup sg2b join sg2a.optionalComponentsImplTentGrp tg2 join tg2.optionalChildrenMembByGrp mb2 join mb2.requiredParentUser pu2 join tg2.requiredOwnerTenant tn2 where sg2.requiredName = :parmPermName and pu2.requiredSecUserId = :parmUserId and tn2.requiredId = :parmTenantId"
		+ " union select sg3.requiredName as requiredName from GiKbJpaSecSysGrp sg3 join sg3.optionalComponentsIncByGrp ig3 join ig3.requiredParentSubGroup sg3a join sg3a.optionalComponentsIncByGrp ig3a join ig3a.requiredParentSubGroup sg3b join sg3b.optionalComponentsIncByGrp ig3b join ig3b.requiredParentSubGroup sg3c join sg3c.optionalComponentsImplTentGrp tg3 join tg3.optionalChildrenMembByGrp mb3 join mb3.requiredParentUser pu3 join tg3.requiredOwnerTenant tn3 where sg3.requiredName = :parmPermName and pu3.requiredSecUserId = :parmUserId and tn3.requiredId = :parmTenantId"
		+ " union select sg4.requiredName as requiredName from GiKbJpaSecSysGrp sg4 join sg4.optionalComponentsIncByGrp ig4 join ig4.requiredParentSubGroup sg4a join sg4a.optionalComponentsIncByGrp ig4a join ig4a.requiredParentSubGroup sg4b join sg4b.optionalComponentsIncByGrp ig4b join ig4b.requiredParentSubGroup sg4c join sg4c.optionalComponentsIncByGrp ig4c join ig4c.requiredParentSubGroup sg4d join sg4d.optionalComponentsImplTentGrp tg4 join tg4.optionalChildrenMembByGrp mb4 join mb4.requiredParentUser pu4  join tg4.requiredOwnerTenant tn4 where sg4.requiredName = :parmPermName and pu4.requiredSecUserId = :parmUserId and tn4.requiredId = :parmTenantId"
		+ " union select sg5.requiredName as requiredName from GiKbJpaSecSysGrp sg5 join sg5.optionalComponentsIncByGrp ig5 join ig5.requiredParentSubGroup sg5a join sg5a.optionalComponentsIncByGrp ig5a join ig5a.requiredParentSubGroup sg5b join sg5b.optionalComponentsIncByGrp ig5b join ig5b.requiredParentSubGroup sg5c join sg5c.optionalComponentsIncByGrp ig5c join ig5c.requiredParentSubGroup sg5d join sg5d.optionalComponentsIncByGrp ig5d join ig5d.requiredParentSubGroup sg5e join sg5e.optionalComponentsImplTentGrp tg5 join tg5.optionalChildrenMembByGrp mb5 join mb5.requiredParentUser pu5 join tg5.requiredOwnerTenant tn5 where sg5.requiredName = :parmPermName and pu5.requiredSecUserId = :parmUserId and tn5.requiredId = :parmTenantId"
		+ " union select sg6.requiredName as requiredName from GiKbJpaSecSysGrp sg6 join sg6.optionalComponentsIncByGrp ig6 join ig6.requiredParentSubGroup sg6a join sg6a.optionalComponentsIncByGrp ig6a join ig6a.requiredParentSubGroup sg6b join sg6b.optionalComponentsIncByGrp ig6b join ig6b.requiredParentSubGroup sg6c join sg6c.optionalComponentsIncByGrp ig6c join ig6c.requiredParentSubGroup sg6d join sg6d.optionalComponentsIncByGrp ig6d join ig6d.requiredParentSubGroup sg6e join sg6e.optionalComponentsIncByGrp ig6e join ig6e.requiredParentSubGroup sg6f join sg6f.optionalComponentsImplTentGrp tg6 join tg6.optionalChildrenMembByGrp mb6 join mb6.requiredParentUser pu6 join tg6.requiredOwnerTenant tn6 where sg6.requiredName = :parmPermName and pu6.requiredSecUserId = :parmUserId and tn6.requiredId = :parmTenantId"
		+ " union select sg7.requiredName as requiredName from GiKbJpaSecSysGrp sg7 join sg7.optionalComponentsIncByGrp ig7 join ig7.requiredParentSubGroup sg7a join sg7a.optionalComponentsIncByGrp ig7a join ig7a.requiredParentSubGroup sg7b join sg7b.optionalComponentsIncByGrp ig7b join ig7b.requiredParentSubGroup sg7c join sg7c.optionalComponentsIncByGrp ig7c join ig7c.requiredParentSubGroup sg7d join sg7d.optionalComponentsIncByGrp ig7d join ig7d.requiredParentSubGroup sg7e join sg7e.optionalComponentsIncByGrp ig7e join ig7e.requiredParentSubGroup sg7f join sg7f.optionalComponentsIncByGrp ig7f join ig7f.requiredParentSubGroup sg7g join sg7g.optionalComponentsImplTentGrp tg7 join tg7.optionalChildrenMembByGrp mb7 join mb7.requiredParentUser pu7 join tg7.requiredOwnerTenant tn7 where sg7.requiredName = :parmPermName and pu7.requiredSecUserId = :parmUserId and tn7.requiredId = :parmTenantId)")
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaSecUser
	implements Comparable<Object>,
		IGiKbSecUser,
		Serializable
{
	@Id
	@Column( name="SecUserId", nullable=false, length=16 )
	protected UUID requiredSecUserId;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredContainerSecUser")
	protected Set<GiKbJpaSecDevice> optionalComponentsSecDev;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredContainerSecUser")
	protected Set<GiKbJpaSecSession> optionalComponentsSecSess;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredParentSecProxy")
	protected Set<GiKbJpaSecSession> optionalChildrenSecProxy;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredParentUser")
	protected Set<GiKbJpaSecGrpMemb> optionalChildrenSecGrpMemb;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredParentUser")
	protected Set<GiKbJpaTSecGrpMemb> optionalChildrenTSecGrpMemb;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="DefDevUserId", referencedColumnName="SecUserId" ),
		@JoinColumn( name="DefDevName", referencedColumnName="DevName" )
	})
	protected GiKbJpaSecDevice optionalLookupDefDev;

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="CreatedAt", nullable=false)
	protected LocalDateTime createdAt = LocalDateTime.now();

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="UpdatedAt", nullable=false)
	protected LocalDateTime updatedAt = LocalDateTime.now();
	@Column( name="login_id", nullable=false, length=32 )
	protected String requiredLoginId;
	@Column( name="email_addr", nullable=false, length=192 )
	protected String requiredEMailAddress;
	@Column( name="em_confuuid", nullable=true, length=16 )
	protected UUID optionalEMailConfirmUuid;
	@Column( name="DefDevUserId", nullable=true, length=16 )
	protected UUID optionalDfltDevUserId;
	@Column( name="DefDevName", nullable=true, length=127 )
	protected String optionalDfltDevName;
	@Column( name="pwd_hash", nullable=false, length=256 )
	protected String requiredPasswordHash;
	@Column( name="pwdrstuuid", nullable=true, length=16 )
	protected UUID optionalPasswordResetUuid;

	public GiKbJpaSecUser() {
		requiredSecUserId = UUID.fromString( IGiKbPubSecUser.SECUSERID_INIT_VALUE.toString() );
		requiredLoginId = IGiKbPubSecUser.LOGINID_INIT_VALUE;
		requiredEMailAddress = IGiKbPubSecUser.EMAILADDRESS_INIT_VALUE;
		optionalEMailConfirmUuid = null;
		optionalDfltDevUserId = null;
		optionalDfltDevName = null;
		requiredPasswordHash = IGiKbPubSecUser.PASSWORDHASH_INIT_VALUE;
		optionalPasswordResetUuid = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecUser.CLASS_CODE );
	}

	@Override
	public List<IGiKbSecDevice> getOptionalComponentsSecDev() {
		List<IGiKbSecDevice> retlist = (optionalComponentsSecDev != null) ? new ArrayList<>(optionalComponentsSecDev) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public List<IGiKbSecSession> getOptionalComponentsSecSess() {
		List<IGiKbSecSession> retlist = (optionalComponentsSecSess != null) ? new ArrayList<>(optionalComponentsSecSess) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public List<IGiKbSecSession> getOptionalChildrenSecProxy() {
		List<IGiKbSecSession> retlist = (optionalChildrenSecProxy != null) ? new ArrayList<>(optionalChildrenSecProxy) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public List<IGiKbSecGrpMemb> getOptionalChildrenSecGrpMemb() {
		List<IGiKbSecGrpMemb> retlist = (optionalChildrenSecGrpMemb != null) ? new ArrayList<>(optionalChildrenSecGrpMemb) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public List<IGiKbTSecGrpMemb> getOptionalChildrenTSecGrpMemb() {
		List<IGiKbTSecGrpMemb> retlist = (optionalChildrenTSecGrpMemb != null) ? new ArrayList<>(optionalChildrenTSecGrpMemb) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public IGiKbSecDevice getOptionalLookupDefDev() {
		return(optionalLookupDefDev);
	}

	@Override
	public void setOptionalLookupDefDev(IGiKbSecDevice argObj) {
		if(argObj == null) {
			optionalLookupDefDev = null;
		}
		else if (argObj instanceof GiKbJpaSecDevice) {
			optionalLookupDefDev = (GiKbJpaSecDevice)argObj;
			if (optionalLookupDefDev != null) {
				optionalDfltDevUserId = optionalLookupDefDev.getRequiredSecUserId();
				optionalDfltDevName = optionalLookupDefDev.getRequiredDevName();
			}
			else {
				optionalDfltDevUserId = null;
				optionalDfltDevName = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupDefDev", "argObj", argObj, "GiKbJpaSecDevice");
		}
	}

	@Override
	public void setOptionalLookupDefDev(IGiKbProtSecDevice argObj) {
		setOptionalLookupDefDev(argObj.getRequiredSecUserId(),
			argObj.getRequiredDevName());
	}

	@Override
	public void setOptionalLookupDefDev(IGiKbPubSecDevice argObj) {
		setOptionalLookupDefDev(argObj.getRequiredSecUserId(),
			argObj.getRequiredDevName());
	}

	@Override
	public void setOptionalLookupDefDev(UUID argDfltDevUserId,
		String argDfltDevName) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupDefDev", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecDeviceTable targetTable = targetBackingSchema.getTableSecDevice();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupDefDev", 0, "IGiKbSchema.getBackingGiKb().getTableSecDevice()");
		}
		IGiKbSecDevice targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argDfltDevUserId, argDfltDevName);
		setOptionalLookupDefDev(targetRec);
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setCreatedByUserId", 1, "value");
		}
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setCreatedAt", 1, "value");
		}
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setUpdatedByUserId", 1, "value");
		}
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setUpdatedAt", 1, "value");
		}
		updatedAt = value;
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return getRequiredSecUserId();
	}

	@Override
	public void setPKey($implCommaIJavaOptAtomType$ requiredSecUserId) {
		this.requiredSecUserId = requiredSecUserId;
	}

	@Override
	public UUID getRequiredSecUserId() {
		return(getPKey().getRequiredSecUserId());
	}

	public void setRequiredSecUserId( UUID value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredSecUserId",
				1,
				"value" );
		}
		getPKey().setRequiredSecUserId(value);
	}

	@Override
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public String getRequiredLoginId() {
		return(requiredLoginId);
	}

	public void setRequiredLoginId( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredLoginId",
				1,
				"value" );
		}
		else if( value.length() > 32 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredLoginId",
				1,
				"value.length()",
				value.length(),
				32 );
		}
		requiredLoginId = value;
	}

	@Override
	public String getRequiredEMailAddress() {
		return(requiredEMailAddress);
	}

	public void setRequiredEMailAddress( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredEMailAddress",
				1,
				"value" );
		}
		else if( value.length() > 192 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredEMailAddress",
				1,
				"value.length()",
				value.length(),
				192 );
		}
		requiredEMailAddress = value;
	}

	@Override
	public UUID getOptionalEMailConfirmUuid() {
		return(optionalEMailConfirmUuid);
	}

	public void setOptionalEMailConfirmUuid( UUID value ) {
		optionalEMailConfirmUuid = value;
	}

	@Override
	public UUID getOptionalDfltDevUserId() {
		return(optionalDfltDevUserId);
	}

	public void setOptionalDfltDevUserId( UUID value ) {
		optionalDfltDevUserId = value;
	}

	@Override
	public String getOptionalDfltDevName() {
		return(optionalDfltDevName);
	}

	public void setOptionalDfltDevName( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalDfltDevName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalDfltDevName = value;
	}

	@Override
	public String getRequiredPasswordHash() {
		return(requiredPasswordHash);
	}

	public void setRequiredPasswordHash( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredPasswordHash",
				1,
				"value" );
		}
		else if( value.length() > 256 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredPasswordHash",
				1,
				"value.length()",
				value.length(),
				256 );
		}
		requiredPasswordHash = value;
	}

	@Override
	public UUID getOptionalPasswordResetUuid() {
		return(optionalPasswordResetUuid);
	}

	public void setOptionalPasswordResetUuid( UUID value ) {
		optionalPasswordResetUuid = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecUser) {
			IGiKbSecUser rhs = (IGiKbSecUser)obj;
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredLoginId() != null ) {
				if( rhs.getRequiredLoginId() != null ) {
					if( ! getRequiredLoginId().equals( rhs.getRequiredLoginId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLoginId() != null ) {
					return( false );
				}
			}
			if( getRequiredEMailAddress() != null ) {
				if( rhs.getRequiredEMailAddress() != null ) {
					if( ! getRequiredEMailAddress().equals( rhs.getRequiredEMailAddress() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredEMailAddress() != null ) {
					return( false );
				}
			}
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					if( ! getOptionalEMailConfirmUuid().equals( rhs.getOptionalEMailConfirmUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( false );
				}
			}
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					if( ! getOptionalDfltDevUserId().equals( rhs.getOptionalDfltDevUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( false );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					if( ! getOptionalDfltDevName().equals( rhs.getOptionalDfltDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( false );
				}
			}
			if( getRequiredPasswordHash() != null ) {
				if( rhs.getRequiredPasswordHash() != null ) {
					if( ! getRequiredPasswordHash().equals( rhs.getRequiredPasswordHash() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredPasswordHash() != null ) {
					return( false );
				}
			}
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					if( ! getOptionalPasswordResetUuid().equals( rhs.getOptionalPasswordResetUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserH) {
			IGiKbSecUserH rhs = (IGiKbSecUserH)obj;
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			if( getRequiredLoginId() != null ) {
				if( rhs.getRequiredLoginId() != null ) {
					if( ! getRequiredLoginId().equals( rhs.getRequiredLoginId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLoginId() != null ) {
					return( false );
				}
			}
			if( getRequiredEMailAddress() != null ) {
				if( rhs.getRequiredEMailAddress() != null ) {
					if( ! getRequiredEMailAddress().equals( rhs.getRequiredEMailAddress() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredEMailAddress() != null ) {
					return( false );
				}
			}
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					if( ! getOptionalEMailConfirmUuid().equals( rhs.getOptionalEMailConfirmUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( false );
				}
			}
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					if( ! getOptionalDfltDevUserId().equals( rhs.getOptionalDfltDevUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( false );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					if( ! getOptionalDfltDevName().equals( rhs.getOptionalDfltDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( false );
				}
			}
			if( getRequiredPasswordHash() != null ) {
				if( rhs.getRequiredPasswordHash() != null ) {
					if( ! getRequiredPasswordHash().equals( rhs.getRequiredPasswordHash() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredPasswordHash() != null ) {
					return( false );
				}
			}
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					if( ! getOptionalPasswordResetUuid().equals( rhs.getOptionalPasswordResetUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserHPKey) {
			IGiKbSecUserHPKey rhs = (IGiKbSecUserHPKey)obj;
			if( getRequiredSecUserId() != null ) {
				if( rhs.getRequiredSecUserId() != null ) {
					if( ! getRequiredSecUserId().equals( rhs.getRequiredSecUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSecUserId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserByULoginIdxKey) {
			IGiKbSecUserByULoginIdxKey rhs = (IGiKbSecUserByULoginIdxKey)obj;
			if( getRequiredLoginId() != null ) {
				if( rhs.getRequiredLoginId() != null ) {
					if( ! getRequiredLoginId().equals( rhs.getRequiredLoginId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLoginId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserByEMConfIdxKey) {
			IGiKbSecUserByEMConfIdxKey rhs = (IGiKbSecUserByEMConfIdxKey)obj;
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					if( ! getOptionalEMailConfirmUuid().equals( rhs.getOptionalEMailConfirmUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserByPwdResetIdxKey) {
			IGiKbSecUserByPwdResetIdxKey rhs = (IGiKbSecUserByPwdResetIdxKey)obj;
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					if( ! getOptionalPasswordResetUuid().equals( rhs.getOptionalPasswordResetUuid() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecUserByDefDevIdxKey) {
			IGiKbSecUserByDefDevIdxKey rhs = (IGiKbSecUserByDefDevIdxKey)obj;
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					if( ! getOptionalDfltDevUserId().equals( rhs.getOptionalDfltDevUserId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( false );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					if( ! getOptionalDfltDevName().equals( rhs.getOptionalDfltDevName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = getPKey().hashCode();
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + getRequiredSecUserId().hashCode();
		if( getRequiredLoginId() != null ) {
			hashCode = hashCode + getRequiredLoginId().hashCode();
		}
		if( getRequiredEMailAddress() != null ) {
			hashCode = hashCode + getRequiredEMailAddress().hashCode();
		}
		if( getOptionalEMailConfirmUuid() != null ) {
			hashCode = hashCode + getOptionalEMailConfirmUuid().hashCode();
		}
		if( getOptionalDfltDevUserId() != null ) {
			hashCode = hashCode + getOptionalDfltDevUserId().hashCode();
		}
		if( getOptionalDfltDevName() != null ) {
			hashCode = hashCode + getOptionalDfltDevName().hashCode();
		}
		if( getRequiredPasswordHash() != null ) {
			hashCode = hashCode + getRequiredPasswordHash().hashCode();
		}
		if( getOptionalPasswordResetUuid() != null ) {
			hashCode = hashCode + getOptionalPasswordResetUuid().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecUser) {
			IGiKbSecUser rhs = (IGiKbSecUser)obj;
			if (getPKey() == null) {
				if (rhs.getPKey() != null) {
					return( -1 );
				}
			}
			else {
				if (rhs.getPKey() == null) {
					return( 1 );
				}
				else {
					cmp = getPKey().compareTo(rhs.getPKey());
					if (cmp != 0) {
						return( cmp );
					}
				}
			}
			cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredLoginId() != null) {
				if (rhs.getRequiredLoginId() != null) {
					cmp = getRequiredLoginId().compareTo( rhs.getRequiredLoginId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLoginId() != null) {
				return( -1 );
			}
			if (getRequiredEMailAddress() != null) {
				if (rhs.getRequiredEMailAddress() != null) {
					cmp = getRequiredEMailAddress().compareTo( rhs.getRequiredEMailAddress() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredEMailAddress() != null) {
				return( -1 );
			}
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					cmp = getOptionalEMailConfirmUuid().compareTo( rhs.getOptionalEMailConfirmUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( -1 );
				}
			}
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					cmp = getOptionalDfltDevUserId().compareTo( rhs.getOptionalDfltDevUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					cmp = getOptionalDfltDevName().compareTo( rhs.getOptionalDfltDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( -1 );
				}
			}
			if (getRequiredPasswordHash() != null) {
				if (rhs.getRequiredPasswordHash() != null) {
					cmp = getRequiredPasswordHash().compareTo( rhs.getRequiredPasswordHash() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredPasswordHash() != null) {
				return( -1 );
			}
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					cmp = getOptionalPasswordResetUuid().compareTo( rhs.getOptionalPasswordResetUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecUserHPKey) {
			IGiKbSecUserHPKey rhs = (IGiKbSecUserHPKey)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecUserH ) {
			IGiKbSecUserH rhs = (IGiKbSecUserH)obj;
			if (getRequiredSecUserId() != null) {
				if (rhs.getRequiredSecUserId() != null) {
					cmp = getRequiredSecUserId().compareTo( rhs.getRequiredSecUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSecUserId() != null) {
				return( -1 );
			}
			cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
			if( cmp != 0 ) {
				return( cmp );
			}
			cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredLoginId() != null) {
				if (rhs.getRequiredLoginId() != null) {
					cmp = getRequiredLoginId().compareTo( rhs.getRequiredLoginId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLoginId() != null) {
				return( -1 );
			}
			if (getRequiredEMailAddress() != null) {
				if (rhs.getRequiredEMailAddress() != null) {
					cmp = getRequiredEMailAddress().compareTo( rhs.getRequiredEMailAddress() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredEMailAddress() != null) {
				return( -1 );
			}
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					cmp = getOptionalEMailConfirmUuid().compareTo( rhs.getOptionalEMailConfirmUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( -1 );
				}
			}
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					cmp = getOptionalDfltDevUserId().compareTo( rhs.getOptionalDfltDevUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					cmp = getOptionalDfltDevName().compareTo( rhs.getOptionalDfltDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( -1 );
				}
			}
			if (getRequiredPasswordHash() != null) {
				if (rhs.getRequiredPasswordHash() != null) {
					cmp = getRequiredPasswordHash().compareTo( rhs.getRequiredPasswordHash() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredPasswordHash() != null) {
				return( -1 );
			}
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					cmp = getOptionalPasswordResetUuid().compareTo( rhs.getOptionalPasswordResetUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecUserByULoginIdxKey) {
			IGiKbSecUserByULoginIdxKey rhs = (IGiKbSecUserByULoginIdxKey)obj;
			if (getRequiredLoginId() != null) {
				if (rhs.getRequiredLoginId() != null) {
					cmp = getRequiredLoginId().compareTo( rhs.getRequiredLoginId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLoginId() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecUserByEMConfIdxKey) {
			IGiKbSecUserByEMConfIdxKey rhs = (IGiKbSecUserByEMConfIdxKey)obj;
			if( getOptionalEMailConfirmUuid() != null ) {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					cmp = getOptionalEMailConfirmUuid().compareTo( rhs.getOptionalEMailConfirmUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEMailConfirmUuid() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecUserByPwdResetIdxKey) {
			IGiKbSecUserByPwdResetIdxKey rhs = (IGiKbSecUserByPwdResetIdxKey)obj;
			if( getOptionalPasswordResetUuid() != null ) {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					cmp = getOptionalPasswordResetUuid().compareTo( rhs.getOptionalPasswordResetUuid() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalPasswordResetUuid() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecUserByDefDevIdxKey) {
			IGiKbSecUserByDefDevIdxKey rhs = (IGiKbSecUserByDefDevIdxKey)obj;
			if( getOptionalDfltDevUserId() != null ) {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					cmp = getOptionalDfltDevUserId().compareTo( rhs.getOptionalDfltDevUserId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevUserId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalDfltDevName() != null ) {
				if( rhs.getOptionalDfltDevName() != null ) {
					cmp = getOptionalDfltDevName().compareTo( rhs.getOptionalDfltDevName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDfltDevName() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbSecUser src ) {
		setSecUser( src );
	}

	@Override
	public void setSecUser( IGiKbSecUser src ) {
		setRequiredSecUserId(src.getRequiredSecUserId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setOptionalLookupDefDev(src.getOptionalLookupDefDev());
		setRequiredLoginId(src.getRequiredLoginId());
		setRequiredEMailAddress(src.getRequiredEMailAddress());
		setOptionalEMailConfirmUuid(src.getOptionalEMailConfirmUuid());
		setOptionalDfltDevUserId(src.getOptionalDfltDevUserId());
		setOptionalDfltDevName(src.getOptionalDfltDevName());
		setRequiredPasswordHash(src.getRequiredPasswordHash());
		setOptionalPasswordResetUuid(src.getOptionalPasswordResetUuid());
	}

	@Override
	public void set( IGiKbSecUserH src ) {
		setSecUser( src );
	}

	@Override
	public void setSecUser( IGiKbSecUserH src ) {
		setRequiredSecUserId(src.getRequiredSecUserId());
		setOptionalLookupDefDev(src.getOptionalDfltDevUserId(),
			src.getOptionalDfltDevName());
		setRequiredLoginId(src.getRequiredLoginId());
		setRequiredEMailAddress(src.getRequiredEMailAddress());
		setOptionalEMailConfirmUuid(src.getOptionalEMailConfirmUuid());
		setOptionalDfltDevUserId(src.getOptionalDfltDevUserId());
		setOptionalDfltDevName(src.getOptionalDfltDevName());
		setRequiredPasswordHash(src.getRequiredPasswordHash());
		setOptionalPasswordResetUuid(src.getOptionalPasswordResetUuid());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = ""
			+ " RequiredSecUserId=" + "\"" + getRequiredSecUserId().toString() + "\""
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredSecUserId=" + "\"" + getRequiredSecUserId().toString() + "\""
			+ " RequiredLoginId=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLoginId() ) + "\""
			+ " RequiredEMailAddress=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredEMailAddress() ) + "\""
			+ " OptionalEMailConfirmUuid=" + ( ( getOptionalEMailConfirmUuid() == null ) ? "null" : "\"" + getOptionalEMailConfirmUuid().toString() + "\"" )
			+ " OptionalDfltDevUserId=" + ( ( getOptionalDfltDevUserId() == null ) ? "null" : "\"" + getOptionalDfltDevUserId().toString() + "\"" )
			+ " OptionalDfltDevName=" + ( ( getOptionalDfltDevName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalDfltDevName() ) + "\"" )
			+ " RequiredPasswordHash=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredPasswordHash() ) + "\""
			+ " OptionalPasswordResetUuid=" + ( ( getOptionalPasswordResetUuid() == null ) ? "null" : "\"" + getOptionalPasswordResetUuid().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaSecUser" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
