// Description: Java 25 JavaFX Schema Interface for BusModel.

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

package server.markhome.giai.v1_1.busmodel.busmodeljavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.fractal.gikbobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;
import server.markhome.giai.v1_1.secure.securejavafx.*;
import server.markhome.giai.v1_1.internet.internetjavafx.*;
import server.markhome.giai.v1_1.fractal.gikbjavafx.*;

/**
 *	The IBusModelJavaFXSchema defines the factory interface for the
 *	for the various panes and components used to construct a GUI interface
 *	using the JavaFX framework.
 */
public interface IBusModelJavaFXSchema
	extends ISecureJavaFXSchema,
		IInterNetJavaFXSchema,
		IGiKbJavaFXSchema
{
	ISecureSchemaObj getSchema();
	void setSchema( ISecureSchemaObj argSchema );

	String getClusterName();
	void setClusterName( String argClusterName );
	ISecureClusterObj getClusterObj();

	String getTenantName();
	void setTenantName( String argTenantName );
	ISecureTenantObj getTenantObj();

	String getSecUserName();
	void setSecUserName( String argSecUserName );
	ISecureSecUserObj getSecUserObj();

	ISecureSecSessionObj getSecSessionObj();

	public IBusModelJavaFXAtomFactory getAtomFactory();

	public IBusModelJavaFXBlobColFactory getBlobColFactory();

	public IBusModelJavaFXBlobDefFactory getBlobDefFactory();

	public IBusModelJavaFXBlobTypeFactory getBlobTypeFactory();

	public IBusModelJavaFXBoolColFactory getBoolColFactory();

	public IBusModelJavaFXBoolDefFactory getBoolDefFactory();

	public IBusModelJavaFXBoolTypeFactory getBoolTypeFactory();

	public IBusModelJavaFXChainFactory getChainFactory();

	public IBusModelJavaFXClearDepFactory getClearDepFactory();

	public IBusModelJavaFXClearSubDep1Factory getClearSubDep1Factory();

	public IBusModelJavaFXClearSubDep2Factory getClearSubDep2Factory();

	public IBusModelJavaFXClearSubDep3Factory getClearSubDep3Factory();

	public IBusModelJavaFXClearTopDepFactory getClearTopDepFactory();

	public ISecureJavaFXClusterFactory getClusterFactory();

	public IBusModelJavaFXDateColFactory getDateColFactory();

	public IBusModelJavaFXDateDefFactory getDateDefFactory();

	public IBusModelJavaFXDateTypeFactory getDateTypeFactory();

	public IBusModelJavaFXDbKeyHash128ColFactory getDbKeyHash128ColFactory();

	public IBusModelJavaFXDbKeyHash128DefFactory getDbKeyHash128DefFactory();

	public IBusModelJavaFXDbKeyHash128GenFactory getDbKeyHash128GenFactory();

	public IBusModelJavaFXDbKeyHash128TypeFactory getDbKeyHash128TypeFactory();

	public IBusModelJavaFXDbKeyHash160ColFactory getDbKeyHash160ColFactory();

	public IBusModelJavaFXDbKeyHash160DefFactory getDbKeyHash160DefFactory();

	public IBusModelJavaFXDbKeyHash160GenFactory getDbKeyHash160GenFactory();

	public IBusModelJavaFXDbKeyHash160TypeFactory getDbKeyHash160TypeFactory();

	public IBusModelJavaFXDbKeyHash224ColFactory getDbKeyHash224ColFactory();

	public IBusModelJavaFXDbKeyHash224DefFactory getDbKeyHash224DefFactory();

	public IBusModelJavaFXDbKeyHash224GenFactory getDbKeyHash224GenFactory();

	public IBusModelJavaFXDbKeyHash224TypeFactory getDbKeyHash224TypeFactory();

	public IBusModelJavaFXDbKeyHash256ColFactory getDbKeyHash256ColFactory();

	public IBusModelJavaFXDbKeyHash256DefFactory getDbKeyHash256DefFactory();

	public IBusModelJavaFXDbKeyHash256GenFactory getDbKeyHash256GenFactory();

	public IBusModelJavaFXDbKeyHash256TypeFactory getDbKeyHash256TypeFactory();

	public IBusModelJavaFXDbKeyHash384ColFactory getDbKeyHash384ColFactory();

	public IBusModelJavaFXDbKeyHash384DefFactory getDbKeyHash384DefFactory();

	public IBusModelJavaFXDbKeyHash384GenFactory getDbKeyHash384GenFactory();

	public IBusModelJavaFXDbKeyHash384TypeFactory getDbKeyHash384TypeFactory();

	public IBusModelJavaFXDbKeyHash512ColFactory getDbKeyHash512ColFactory();

	public IBusModelJavaFXDbKeyHash512DefFactory getDbKeyHash512DefFactory();

	public IBusModelJavaFXDbKeyHash512GenFactory getDbKeyHash512GenFactory();

	public IBusModelJavaFXDbKeyHash512TypeFactory getDbKeyHash512TypeFactory();

	public IBusModelJavaFXDelDepFactory getDelDepFactory();

	public IBusModelJavaFXDelSubDep1Factory getDelSubDep1Factory();

	public IBusModelJavaFXDelSubDep2Factory getDelSubDep2Factory();

	public IBusModelJavaFXDelSubDep3Factory getDelSubDep3Factory();

	public IBusModelJavaFXDelTopDepFactory getDelTopDepFactory();

	public IBusModelJavaFXDoubleColFactory getDoubleColFactory();

	public IBusModelJavaFXDoubleDefFactory getDoubleDefFactory();

	public IBusModelJavaFXDoubleTypeFactory getDoubleTypeFactory();

	public IBusModelJavaFXEnumDefFactory getEnumDefFactory();

	public IBusModelJavaFXEnumTagFactory getEnumTagFactory();

	public IBusModelJavaFXEnumTypeFactory getEnumTypeFactory();

	public IBusModelJavaFXFloatColFactory getFloatColFactory();

	public IBusModelJavaFXFloatDefFactory getFloatDefFactory();

	public IBusModelJavaFXFloatTypeFactory getFloatTypeFactory();

	public ISecureJavaFXISOCcyFactory getISOCcyFactory();

	public ISecureJavaFXISOCtryFactory getISOCtryFactory();

	public ISecureJavaFXISOCtryCcyFactory getISOCtryCcyFactory();

	public ISecureJavaFXISOCtryLangFactory getISOCtryLangFactory();

	public ISecureJavaFXISOLangFactory getISOLangFactory();

	public ISecureJavaFXISOTZoneFactory getISOTZoneFactory();

	public IBusModelJavaFXId16GenFactory getId16GenFactory();

	public IBusModelJavaFXId32GenFactory getId32GenFactory();

	public IBusModelJavaFXId64GenFactory getId64GenFactory();

	public IBusModelJavaFXIndexFactory getIndexFactory();

	public IBusModelJavaFXIndexColFactory getIndexColFactory();

	public IBusModelJavaFXIndexTweakFactory getIndexTweakFactory();

	public IBusModelJavaFXInt16ColFactory getInt16ColFactory();

	public IBusModelJavaFXInt16DefFactory getInt16DefFactory();

	public IBusModelJavaFXInt16TypeFactory getInt16TypeFactory();

	public IBusModelJavaFXInt32ColFactory getInt32ColFactory();

	public IBusModelJavaFXInt32DefFactory getInt32DefFactory();

	public IBusModelJavaFXInt32TypeFactory getInt32TypeFactory();

	public IBusModelJavaFXInt64ColFactory getInt64ColFactory();

	public IBusModelJavaFXInt64DefFactory getInt64DefFactory();

	public IBusModelJavaFXInt64TypeFactory getInt64TypeFactory();

	public IInterNetJavaFXLicenseFactory getLicenseFactory();

	public IInterNetJavaFXMajorVersionFactory getMajorVersionFactory();

	public IInterNetJavaFXMimeTypeFactory getMimeTypeFactory();

	public IInterNetJavaFXMinorVersionFactory getMinorVersionFactory();

	public IBusModelJavaFXNmTokenColFactory getNmTokenColFactory();

	public IBusModelJavaFXNmTokenDefFactory getNmTokenDefFactory();

	public IBusModelJavaFXNmTokenTypeFactory getNmTokenTypeFactory();

	public IBusModelJavaFXNmTokensColFactory getNmTokensColFactory();

	public IBusModelJavaFXNmTokensDefFactory getNmTokensDefFactory();

	public IBusModelJavaFXNmTokensTypeFactory getNmTokensTypeFactory();

	public IBusModelJavaFXNumberColFactory getNumberColFactory();

	public IBusModelJavaFXNumberDefFactory getNumberDefFactory();

	public IBusModelJavaFXNumberTypeFactory getNumberTypeFactory();

	public IBusModelJavaFXParamFactory getParamFactory();

	public IBusModelJavaFXPopDepFactory getPopDepFactory();

	public IBusModelJavaFXPopSubDep1Factory getPopSubDep1Factory();

	public IBusModelJavaFXPopSubDep2Factory getPopSubDep2Factory();

	public IBusModelJavaFXPopSubDep3Factory getPopSubDep3Factory();

	public IBusModelJavaFXPopTopDepFactory getPopTopDepFactory();

	public IBusModelJavaFXRelationFactory getRelationFactory();

	public IBusModelJavaFXRelationColFactory getRelationColFactory();

	public IBusModelJavaFXRoleDefFactory getRoleDefFactory();

	public IBusModelJavaFXSchemaDefFactory getSchemaDefFactory();

	public IBusModelJavaFXSchemaRefFactory getSchemaRefFactory();

	public IBusModelJavaFXSchemaRoleFactory getSchemaRoleFactory();

	public IBusModelJavaFXSchemaTweakFactory getSchemaTweakFactory();

	public IBusModelJavaFXScopeFactory getScopeFactory();

	public ISecureJavaFXSecClusGrpFactory getSecClusGrpFactory();

	public ISecureJavaFXSecClusGrpMembFactory getSecClusGrpMembFactory();

	public ISecureJavaFXSecClusRoleFactory getSecClusRoleFactory();

	public ISecureJavaFXSecClusRoleMembFactory getSecClusRoleMembFactory();

	public ISecureJavaFXSecSessionFactory getSecSessionFactory();

	public ISecureJavaFXSecSysGrpFactory getSecSysGrpFactory();

	public ISecureJavaFXSecSysGrpIncFactory getSecSysGrpIncFactory();

	public ISecureJavaFXSecSysGrpMembFactory getSecSysGrpMembFactory();

	public ISecureJavaFXSecSysRoleFactory getSecSysRoleFactory();

	public ISecureJavaFXSecSysRoleEnablesFactory getSecSysRoleEnablesFactory();

	public ISecureJavaFXSecSysRoleMembFactory getSecSysRoleMembFactory();

	public ISecureJavaFXSecTentGrpFactory getSecTentGrpFactory();

	public ISecureJavaFXSecTentGrpMembFactory getSecTentGrpMembFactory();

	public ISecureJavaFXSecTentRoleFactory getSecTentRoleFactory();

	public ISecureJavaFXSecTentRoleMembFactory getSecTentRoleMembFactory();

	public ISecureJavaFXSecUserFactory getSecUserFactory();

	public ISecureJavaFXSecUserEMConfFactory getSecUserEMConfFactory();

	public ISecureJavaFXSecUserPWHistoryFactory getSecUserPWHistoryFactory();

	public ISecureJavaFXSecUserPWResetFactory getSecUserPWResetFactory();

	public ISecureJavaFXSecUserPasswordFactory getSecUserPasswordFactory();

	public IBusModelJavaFXServerListFuncFactory getServerListFuncFactory();

	public IBusModelJavaFXServerMethodFactory getServerMethodFactory();

	public IBusModelJavaFXServerObjFuncFactory getServerObjFuncFactory();

	public IBusModelJavaFXServerProcFactory getServerProcFactory();

	public IBusModelJavaFXStringColFactory getStringColFactory();

	public IBusModelJavaFXStringDefFactory getStringDefFactory();

	public IBusModelJavaFXStringTypeFactory getStringTypeFactory();

	public IInterNetJavaFXSubProjectFactory getSubProjectFactory();

	public ISecureJavaFXSysClusterFactory getSysClusterFactory();

	public IBusModelJavaFXTZDateColFactory getTZDateColFactory();

	public IBusModelJavaFXTZDateDefFactory getTZDateDefFactory();

	public IBusModelJavaFXTZDateTypeFactory getTZDateTypeFactory();

	public IBusModelJavaFXTZTimeColFactory getTZTimeColFactory();

	public IBusModelJavaFXTZTimeDefFactory getTZTimeDefFactory();

	public IBusModelJavaFXTZTimeTypeFactory getTZTimeTypeFactory();

	public IBusModelJavaFXTZTimestampColFactory getTZTimestampColFactory();

	public IBusModelJavaFXTZTimestampDefFactory getTZTimestampDefFactory();

	public IBusModelJavaFXTZTimestampTypeFactory getTZTimestampTypeFactory();

	public IBusModelJavaFXTableFactory getTableFactory();

	public IBusModelJavaFXTableColFactory getTableColFactory();

	public ISecureJavaFXTableInfoFactory getTableInfoFactory();

	public IBusModelJavaFXTableTweakFactory getTableTweakFactory();

	public ISecureJavaFXTenantFactory getTenantFactory();

	public IBusModelJavaFXTextColFactory getTextColFactory();

	public IBusModelJavaFXTextDefFactory getTextDefFactory();

	public IBusModelJavaFXTextTypeFactory getTextTypeFactory();

	public IBusModelJavaFXTimeColFactory getTimeColFactory();

	public IBusModelJavaFXTimeDefFactory getTimeDefFactory();

	public IBusModelJavaFXTimeTypeFactory getTimeTypeFactory();

	public IBusModelJavaFXTimestampColFactory getTimestampColFactory();

	public IBusModelJavaFXTimestampDefFactory getTimestampDefFactory();

	public IBusModelJavaFXTimestampTypeFactory getTimestampTypeFactory();

	public IInterNetJavaFXTldFactory getTldFactory();

	public IBusModelJavaFXTokenColFactory getTokenColFactory();

	public IBusModelJavaFXTokenDefFactory getTokenDefFactory();

	public IBusModelJavaFXTokenTypeFactory getTokenTypeFactory();

	public IInterNetJavaFXTopDomainFactory getTopDomainFactory();

	public IInterNetJavaFXTopProjectFactory getTopProjectFactory();

	public IBusModelJavaFXTweakFactory getTweakFactory();

	public IBusModelJavaFXUInt16ColFactory getUInt16ColFactory();

	public IBusModelJavaFXUInt16DefFactory getUInt16DefFactory();

	public IBusModelJavaFXUInt16TypeFactory getUInt16TypeFactory();

	public IBusModelJavaFXUInt32ColFactory getUInt32ColFactory();

	public IBusModelJavaFXUInt32DefFactory getUInt32DefFactory();

	public IBusModelJavaFXUInt32TypeFactory getUInt32TypeFactory();

	public IBusModelJavaFXUInt64ColFactory getUInt64ColFactory();

	public IBusModelJavaFXUInt64DefFactory getUInt64DefFactory();

	public IBusModelJavaFXUInt64TypeFactory getUInt64TypeFactory();

	public IInterNetJavaFXURLProtocolFactory getURLProtocolFactory();

	public IBusModelJavaFXUuid6ColFactory getUuid6ColFactory();

	public IBusModelJavaFXUuid6DefFactory getUuid6DefFactory();

	public IBusModelJavaFXUuid6GenFactory getUuid6GenFactory();

	public IBusModelJavaFXUuid6TypeFactory getUuid6TypeFactory();

	public IBusModelJavaFXUuidColFactory getUuidColFactory();

	public IBusModelJavaFXUuidDefFactory getUuidDefFactory();

	public IBusModelJavaFXUuidGenFactory getUuidGenFactory();

	public IBusModelJavaFXUuidTypeFactory getUuidTypeFactory();

	public IBusModelJavaFXValueFactory getValueFactory();
}
