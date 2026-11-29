// Description: Java 25 JavaFX Schema for GiKb.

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

package server.markhome.giai.v1_1.gikb.gikbjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbJavaFXSchema
implements IGiKbJavaFXSchema
{
	protected IGiKbSchemaObj schema = null;
	protected String clusterName = "system";
	protected IGiKbClusterObj clusterObj = null;
	protected String tenantName = "system";
	protected IGiKbTenantObj tenantObj = null;
	protected String secUserName = "system";
	protected IGiKbSecUserObj secUserObj = null;
	protected IGiKbSecSessionObj secSessionObj = null;
	protected IGiKbJavaFXClusterFactory factoryCluster = null;
	protected IGiKbJavaFXDefClassFactory factoryDefClass = null;
	protected IGiKbJavaFXGelBoilerplateFactory factoryGelBoilerplate = null;
	protected IGiKbJavaFXGelBuiltinFactory factoryGelBuiltin = null;
	protected IGiKbJavaFXGelCacheFactory factoryGelCache = null;
	protected IGiKbJavaFXGelCallFactory factoryGelCall = null;
	protected IGiKbJavaFXGelConstrainFactory factoryGelConstrain = null;
	protected IGiKbJavaFXGelCounterFactory factoryGelCounter = null;
	protected IGiKbJavaFXGelErrorFactory factoryGelError = null;
	protected IGiKbJavaFXGelExecutableFactory factoryGelExecutable = null;
	protected IGiKbJavaFXGelExpansionFactory factoryGelExpansion = null;
	protected IGiKbJavaFXGelInstructionFactory factoryGelInstruction = null;
	protected IGiKbJavaFXGelIteratorFactory factoryGelIterator = null;
	protected IGiKbJavaFXGelModifierFactory factoryGelModifier = null;
	protected IGiKbJavaFXGelPopFactory factoryGelPop = null;
	protected IGiKbJavaFXGelPrefixLineFactory factoryGelPrefixLine = null;
	protected IGiKbJavaFXGelReferenceFactory factoryGelReference = null;
	protected IGiKbJavaFXGelSequenceFactory factoryGelSequence = null;
	protected IGiKbJavaFXGelSpreadFactory factoryGelSpread = null;
	protected IGiKbJavaFXGelSwitchFactory factoryGelSwitch = null;
	protected IGiKbJavaFXGelSwitchLimbFactory factoryGelSwitchLimb = null;
	protected IGiKbJavaFXGenBindFactory factoryGenBind = null;
	protected IGiKbJavaFXGenFileFactory factoryGenFile = null;
	protected IGiKbJavaFXGenItemFactory factoryGenItem = null;
	protected IGiKbJavaFXGenIteratorFactory factoryGenIterator = null;
	protected IGiKbJavaFXGenReferenceFactory factoryGenReference = null;
	protected IGiKbJavaFXGenRuleFactory factoryGenRule = null;
	protected IGiKbJavaFXGenTruncFactory factoryGenTrunc = null;
	protected IGiKbJavaFXHostNodeFactory factoryHostNode = null;
	protected IGiKbJavaFXRuleCartFactory factoryRuleCart = null;
	protected IGiKbJavaFXRuleTypeFactory factoryRuleType = null;
	protected IGiKbJavaFXSecAppFactory factorySecApp = null;
	protected IGiKbJavaFXSecDeviceFactory factorySecDevice = null;
	protected IGiKbJavaFXSecFormFactory factorySecForm = null;
	protected IGiKbJavaFXSecGroupFactory factorySecGroup = null;
	protected IGiKbJavaFXSecGroupFormFactory factorySecGroupForm = null;
	protected IGiKbJavaFXSecGrpIncFactory factorySecGrpInc = null;
	protected IGiKbJavaFXSecGrpMembFactory factorySecGrpMemb = null;
	protected IGiKbJavaFXSecSessionFactory factorySecSession = null;
	protected IGiKbJavaFXSecUserFactory factorySecUser = null;
	protected IGiKbJavaFXSysClusterFactory factorySysCluster = null;
	protected IGiKbJavaFXTSecGroupFactory factoryTSecGroup = null;
	protected IGiKbJavaFXTSecGrpIncFactory factoryTSecGrpInc = null;
	protected IGiKbJavaFXTSecGrpMembFactory factoryTSecGrpMemb = null;
	protected IGiKbJavaFXTenantFactory factoryTenant = null;
	protected IGiKbJavaFXToolFactory factoryTool = null;
	protected IGiKbJavaFXToolSetFactory factoryToolSet = null;

	public GiKbJavaFXSchema() {
		GiKbJavaFX.init();
	}

	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( IGiKbSchemaObj argSchema ) {
		final String S_ProcName = "setSchema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		if( ! ( argSchema instanceof IGiKbSchemaObj ) ) {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"argSchema",
				argSchema,
				"IGiKbSchemaObj" );
		}
		schema = (IGiKbSchemaObj)argSchema;
	}

	public String getClusterName() {
		return( clusterName );
	}

	public void setClusterName( String argClusterName ) {
		final String S_ProcName = "setClusterName";
		if( ( argClusterName == null ) || ( argClusterName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argClusterName" );
		}
		clusterName = argClusterName;
		clusterObj = null;
	}

	public IGiKbClusterObj getClusterObj() {
		if( clusterObj == null ) {
			if( schema != null ) {
				clusterObj = schema.getClusterTableObj().readClusterByUDomNameIdx( clusterName );
			}
			if( clusterObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getClusterObj",
					"UniqueDomainName",
					"UniqueDomainName",
					clusterName );
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getClusterObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "Cluster"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "Cluster") );
		}
		return( clusterObj );
	}

	public String getTenantName() {
		return( tenantName );
	}

	public void setTenantName( String argTenantName ) {
		final String S_ProcName = "setTenantName";
		if( ( argTenantName == null ) || ( argTenantName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argTenantName" );
		}
		tenantName = argTenantName;
		tenantObj = null;
	}

	public IGiKbTenantObj getTenantObj() {
		if( tenantObj == null ) {
			if( schema != null ) {
				tenantObj = schema.getTenantTableObj().readTenantByUNameIdx( getClusterObj().getRequiredId(), tenantName );
			}
			if( tenantObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getTenantObj",
					"UniqueTenantName",
					"UniqueTenantName",
					new Object() {	protected CFLibDbKeyHash256 clusterId = getClusterObj().getRequiredId();
						protected String name = tenantName; } );
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getTenantObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "Tenant"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "Tenant") );
		}
		return( tenantObj );
	}

	public String getSecUserName() {
		return( secUserName );
	}

	public void setSecUserName( String argSecUserName ) {
		final String S_ProcName = "setSecUserName";
		if( ( argSecUserName == null ) || ( argSecUserName.length() <= 0 ) ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"argSecUserName" );
		}
		secUserName = argSecUserName;
		secUserObj = null;
	}

	public IGiKbSecUserObj getSecUserObj() {
		if( secUserObj == null ) {
			if( schema != null ) {
				secUserObj = schema.getSecUserTableObj().readSecUserByULoginIdx( secUserName );
			}
			if( secUserObj == null ) {
				throw IYCFDataNotFoundException.getService().getInstance( getClass(),
					"getSecUserObj",
					"UniqueLogin",
					"UniqueLogin",
					secUserName );

			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getSecUserObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "SecUser"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "SecUser") );
		}
		return( secUserObj );
	}

	public IGiKbSecSessionObj getSecSessionObj() {
		if( secSessionObj == null ) {
			if( schema != null ) {
				getClusterObj();
				getTenantObj();
				getSecUserObj();
				secSessionObj = schema.getSecSessionTableObj().newInstance();
				IGiKbSecSessionEditObj sessionEdit = secSessionObj.beginEdit();
				sessionEdit.setRequiredSecUserId( secUserObj.getPKey() );
				sessionEdit.setRequiredStart( LocalDateTime.now() );
				sessionEdit.setOptionalFinish( null );
				secSessionObj = sessionEdit.create();
				sessionEdit = null;
			}
		}
		else {
			throw IYCFRuntimeException.getService().getInstance( getClass(),
				"getSecSessionObj",
				String.format(Inz.x("cflib.common.CannotResolveWithoutCnx"), "SecSession"),
				String.format(Inz.s("cflib.common.CannotResolveWithoutCnx"), "SecSession") );
		}
		return( secSessionObj );
	}

	public IGiKbJavaFXClusterFactory getClusterFactory() {
		if( factoryCluster == null ) {
			factoryCluster = new GiKbJavaFXClusterFactory( this );
		}
		return( factoryCluster );
	}

	public IGiKbJavaFXDefClassFactory getDefClassFactory() {
		if( factoryDefClass == null ) {
			factoryDefClass = new GiKbJavaFXDefClassFactory( this );
		}
		return( factoryDefClass );
	}

	public IGiKbJavaFXGelBoilerplateFactory getGelBoilerplateFactory() {
		if( factoryGelBoilerplate == null ) {
			factoryGelBoilerplate = new GiKbJavaFXGelBoilerplateFactory( this );
		}
		return( factoryGelBoilerplate );
	}

	public IGiKbJavaFXGelBuiltinFactory getGelBuiltinFactory() {
		if( factoryGelBuiltin == null ) {
			factoryGelBuiltin = new GiKbJavaFXGelBuiltinFactory( this );
		}
		return( factoryGelBuiltin );
	}

	public IGiKbJavaFXGelCacheFactory getGelCacheFactory() {
		if( factoryGelCache == null ) {
			factoryGelCache = new GiKbJavaFXGelCacheFactory( this );
		}
		return( factoryGelCache );
	}

	public IGiKbJavaFXGelCallFactory getGelCallFactory() {
		if( factoryGelCall == null ) {
			factoryGelCall = new GiKbJavaFXGelCallFactory( this );
		}
		return( factoryGelCall );
	}

	public IGiKbJavaFXGelConstrainFactory getGelConstrainFactory() {
		if( factoryGelConstrain == null ) {
			factoryGelConstrain = new GiKbJavaFXGelConstrainFactory( this );
		}
		return( factoryGelConstrain );
	}

	public IGiKbJavaFXGelCounterFactory getGelCounterFactory() {
		if( factoryGelCounter == null ) {
			factoryGelCounter = new GiKbJavaFXGelCounterFactory( this );
		}
		return( factoryGelCounter );
	}

	public IGiKbJavaFXGelErrorFactory getGelErrorFactory() {
		if( factoryGelError == null ) {
			factoryGelError = new GiKbJavaFXGelErrorFactory( this );
		}
		return( factoryGelError );
	}

	public IGiKbJavaFXGelExecutableFactory getGelExecutableFactory() {
		if( factoryGelExecutable == null ) {
			factoryGelExecutable = new GiKbJavaFXGelExecutableFactory( this );
		}
		return( factoryGelExecutable );
	}

	public IGiKbJavaFXGelExpansionFactory getGelExpansionFactory() {
		if( factoryGelExpansion == null ) {
			factoryGelExpansion = new GiKbJavaFXGelExpansionFactory( this );
		}
		return( factoryGelExpansion );
	}

	public IGiKbJavaFXGelInstructionFactory getGelInstructionFactory() {
		if( factoryGelInstruction == null ) {
			factoryGelInstruction = new GiKbJavaFXGelInstructionFactory( this );
		}
		return( factoryGelInstruction );
	}

	public IGiKbJavaFXGelIteratorFactory getGelIteratorFactory() {
		if( factoryGelIterator == null ) {
			factoryGelIterator = new GiKbJavaFXGelIteratorFactory( this );
		}
		return( factoryGelIterator );
	}

	public IGiKbJavaFXGelModifierFactory getGelModifierFactory() {
		if( factoryGelModifier == null ) {
			factoryGelModifier = new GiKbJavaFXGelModifierFactory( this );
		}
		return( factoryGelModifier );
	}

	public IGiKbJavaFXGelPopFactory getGelPopFactory() {
		if( factoryGelPop == null ) {
			factoryGelPop = new GiKbJavaFXGelPopFactory( this );
		}
		return( factoryGelPop );
	}

	public IGiKbJavaFXGelPrefixLineFactory getGelPrefixLineFactory() {
		if( factoryGelPrefixLine == null ) {
			factoryGelPrefixLine = new GiKbJavaFXGelPrefixLineFactory( this );
		}
		return( factoryGelPrefixLine );
	}

	public IGiKbJavaFXGelReferenceFactory getGelReferenceFactory() {
		if( factoryGelReference == null ) {
			factoryGelReference = new GiKbJavaFXGelReferenceFactory( this );
		}
		return( factoryGelReference );
	}

	public IGiKbJavaFXGelSequenceFactory getGelSequenceFactory() {
		if( factoryGelSequence == null ) {
			factoryGelSequence = new GiKbJavaFXGelSequenceFactory( this );
		}
		return( factoryGelSequence );
	}

	public IGiKbJavaFXGelSpreadFactory getGelSpreadFactory() {
		if( factoryGelSpread == null ) {
			factoryGelSpread = new GiKbJavaFXGelSpreadFactory( this );
		}
		return( factoryGelSpread );
	}

	public IGiKbJavaFXGelSwitchFactory getGelSwitchFactory() {
		if( factoryGelSwitch == null ) {
			factoryGelSwitch = new GiKbJavaFXGelSwitchFactory( this );
		}
		return( factoryGelSwitch );
	}

	public IGiKbJavaFXGelSwitchLimbFactory getGelSwitchLimbFactory() {
		if( factoryGelSwitchLimb == null ) {
			factoryGelSwitchLimb = new GiKbJavaFXGelSwitchLimbFactory( this );
		}
		return( factoryGelSwitchLimb );
	}

	public IGiKbJavaFXGenBindFactory getGenBindFactory() {
		if( factoryGenBind == null ) {
			factoryGenBind = new GiKbJavaFXGenBindFactory( this );
		}
		return( factoryGenBind );
	}

	public IGiKbJavaFXGenFileFactory getGenFileFactory() {
		if( factoryGenFile == null ) {
			factoryGenFile = new GiKbJavaFXGenFileFactory( this );
		}
		return( factoryGenFile );
	}

	public IGiKbJavaFXGenItemFactory getGenItemFactory() {
		if( factoryGenItem == null ) {
			factoryGenItem = new GiKbJavaFXGenItemFactory( this );
		}
		return( factoryGenItem );
	}

	public IGiKbJavaFXGenIteratorFactory getGenIteratorFactory() {
		if( factoryGenIterator == null ) {
			factoryGenIterator = new GiKbJavaFXGenIteratorFactory( this );
		}
		return( factoryGenIterator );
	}

	public IGiKbJavaFXGenReferenceFactory getGenReferenceFactory() {
		if( factoryGenReference == null ) {
			factoryGenReference = new GiKbJavaFXGenReferenceFactory( this );
		}
		return( factoryGenReference );
	}

	public IGiKbJavaFXGenRuleFactory getGenRuleFactory() {
		if( factoryGenRule == null ) {
			factoryGenRule = new GiKbJavaFXGenRuleFactory( this );
		}
		return( factoryGenRule );
	}

	public IGiKbJavaFXGenTruncFactory getGenTruncFactory() {
		if( factoryGenTrunc == null ) {
			factoryGenTrunc = new GiKbJavaFXGenTruncFactory( this );
		}
		return( factoryGenTrunc );
	}

	public IGiKbJavaFXHostNodeFactory getHostNodeFactory() {
		if( factoryHostNode == null ) {
			factoryHostNode = new GiKbJavaFXHostNodeFactory( this );
		}
		return( factoryHostNode );
	}

	public IGiKbJavaFXRuleCartFactory getRuleCartFactory() {
		if( factoryRuleCart == null ) {
			factoryRuleCart = new GiKbJavaFXRuleCartFactory( this );
		}
		return( factoryRuleCart );
	}

	public IGiKbJavaFXRuleTypeFactory getRuleTypeFactory() {
		if( factoryRuleType == null ) {
			factoryRuleType = new GiKbJavaFXRuleTypeFactory( this );
		}
		return( factoryRuleType );
	}

	public IGiKbJavaFXSecAppFactory getSecAppFactory() {
		if( factorySecApp == null ) {
			factorySecApp = new GiKbJavaFXSecAppFactory( this );
		}
		return( factorySecApp );
	}

	public IGiKbJavaFXSecDeviceFactory getSecDeviceFactory() {
		if( factorySecDevice == null ) {
			factorySecDevice = new GiKbJavaFXSecDeviceFactory( this );
		}
		return( factorySecDevice );
	}

	public IGiKbJavaFXSecFormFactory getSecFormFactory() {
		if( factorySecForm == null ) {
			factorySecForm = new GiKbJavaFXSecFormFactory( this );
		}
		return( factorySecForm );
	}

	public IGiKbJavaFXSecGroupFactory getSecGroupFactory() {
		if( factorySecGroup == null ) {
			factorySecGroup = new GiKbJavaFXSecGroupFactory( this );
		}
		return( factorySecGroup );
	}

	public IGiKbJavaFXSecGroupFormFactory getSecGroupFormFactory() {
		if( factorySecGroupForm == null ) {
			factorySecGroupForm = new GiKbJavaFXSecGroupFormFactory( this );
		}
		return( factorySecGroupForm );
	}

	public IGiKbJavaFXSecGrpIncFactory getSecGrpIncFactory() {
		if( factorySecGrpInc == null ) {
			factorySecGrpInc = new GiKbJavaFXSecGrpIncFactory( this );
		}
		return( factorySecGrpInc );
	}

	public IGiKbJavaFXSecGrpMembFactory getSecGrpMembFactory() {
		if( factorySecGrpMemb == null ) {
			factorySecGrpMemb = new GiKbJavaFXSecGrpMembFactory( this );
		}
		return( factorySecGrpMemb );
	}

	public IGiKbJavaFXSecSessionFactory getSecSessionFactory() {
		if( factorySecSession == null ) {
			factorySecSession = new GiKbJavaFXSecSessionFactory( this );
		}
		return( factorySecSession );
	}

	public IGiKbJavaFXSecUserFactory getSecUserFactory() {
		if( factorySecUser == null ) {
			factorySecUser = new GiKbJavaFXSecUserFactory( this );
		}
		return( factorySecUser );
	}

	public IGiKbJavaFXSysClusterFactory getSysClusterFactory() {
		if( factorySysCluster == null ) {
			factorySysCluster = new GiKbJavaFXSysClusterFactory( this );
		}
		return( factorySysCluster );
	}

	public IGiKbJavaFXTSecGroupFactory getTSecGroupFactory() {
		if( factoryTSecGroup == null ) {
			factoryTSecGroup = new GiKbJavaFXTSecGroupFactory( this );
		}
		return( factoryTSecGroup );
	}

	public IGiKbJavaFXTSecGrpIncFactory getTSecGrpIncFactory() {
		if( factoryTSecGrpInc == null ) {
			factoryTSecGrpInc = new GiKbJavaFXTSecGrpIncFactory( this );
		}
		return( factoryTSecGrpInc );
	}

	public IGiKbJavaFXTSecGrpMembFactory getTSecGrpMembFactory() {
		if( factoryTSecGrpMemb == null ) {
			factoryTSecGrpMemb = new GiKbJavaFXTSecGrpMembFactory( this );
		}
		return( factoryTSecGrpMemb );
	}

	public IGiKbJavaFXTenantFactory getTenantFactory() {
		if( factoryTenant == null ) {
			factoryTenant = new GiKbJavaFXTenantFactory( this );
		}
		return( factoryTenant );
	}

	public IGiKbJavaFXToolFactory getToolFactory() {
		if( factoryTool == null ) {
			factoryTool = new GiKbJavaFXToolFactory( this );
		}
		return( factoryTool );
	}

	public IGiKbJavaFXToolSetFactory getToolSetFactory() {
		if( factoryToolSet == null ) {
			factoryToolSet = new GiKbJavaFXToolSetFactory( this );
		}
		return( factoryToolSet );
	}
}
