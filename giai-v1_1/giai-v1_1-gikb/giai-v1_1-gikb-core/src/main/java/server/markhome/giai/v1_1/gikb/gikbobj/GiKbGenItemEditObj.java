// Description: Java 25 edit object instance implementation for GiKb GenItem.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGenItemEditObj
	implements IGiKbGenItemEditObj
{
	protected IGiKbGenItemObj orig;
	protected IGiKbGenItem rec;
	protected IGiKbTenantObj requiredOwnerTenant;
	protected IGiKbRuleCartObj requiredContainerCartridge;
	protected IGiKbRuleTypeObj requiredLookupRuleType;
	protected IGiKbToolSetObj requiredLookupToolSet;
	protected IGiKbDefClassObj optionalLookupScopeDef;
	protected IGiKbDefClassObj requiredLookupGenDef;
	protected IGiKbGelExecutableObj optionalComponentsGelExec;
	protected IGiKbGenItemObj optionalLookupProbe;

	public GiKbGenItemEditObj( IGiKbGenItemObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbGenItem origRec = orig.getRec();
		rec.set( origRec );
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGenItemTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenItem" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbRuleCartObj scope = getRequiredContainerCartridge();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbGenItemObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGenItemObj retobj = getSchema().getGenItemTableObj().realiseGenItem( (IGiKbGenItemObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGenItem().forget();
	}

	@Override
	public IGiKbGenItemObj read() {
		IGiKbGenItemObj retval = getOrigAsGenItem().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGenItemObj read( boolean forceRead ) {
		IGiKbGenItemObj retval = getOrigAsGenItem().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGenItemObj create() {
		copyRecToOrig();
		IGiKbGenItemObj retobj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getGenItemTableObj().createGenItem( getOrigAsGenItem() );
		if( retobj == getOrigAsGenItem() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGenItemEditObj update() {
		getSchema().getGenItemTableObj().updateGenItem( (IGiKbGenItemObj)this );
		return( null );
	}

	@Override
	public GiKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGenItemTableObj().deleteGenItem( getOrigAsGenItem() );
		return( null );
	}

	@Override
	public IGiKbGenItemTableObj getGenItemTable() {
		return( orig.getSchema().getGenItemTableObj() );
	}

	@Override
	public IGiKbGenItemEditObj getEdit() {
		return( (IGiKbGenItemEditObj)this );
	}

	@Override
	public IGiKbGenItemEditObj getEditAsGenItem() {
		return( (IGiKbGenItemEditObj)this );
	}

	@Override
	public IGiKbGenItemEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbGenItemObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbGenItemObj getOrigAsGenItem() {
		return( (IGiKbGenItemObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			rec = getOrigAsGenItem().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( rec != value ) {
			rec = value;
			requiredOwnerTenant = null;
			requiredContainerCartridge = null;
			requiredLookupRuleType = null;
			requiredLookupToolSet = null;
			optionalLookupScopeDef = null;
			requiredLookupGenDef = null;
			optionalLookupProbe = null;
		}
	}

	@Override
	public IGiKbGenItem getGenItemRec() {
		return( (IGiKbGenItem)getRec() );
	}

	@Override
	public IGiKbGenItemPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbGenItemPKey value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredCartridgeId() {
		return( getPKey().getRequiredCartridgeId() );
	}

	@Override
	public long getRequiredItemId() {
		return( getPKey().getRequiredItemId() );
	}

	@Override
	public void setRequiredItemId(long value) {
		if ((getPKey().getRequiredItemId() != value ) || ( getGenItemRec().getRequiredItemId() != value )) {
			getPKey().setRequiredItemId(value);
			getGenItemRec().setRequiredItemId( value );
		}
	}

	@Override
	public short getRequiredRuleTypeId() {
		return( getGenItemRec().getRequiredRuleTypeId() );
	}

	@Override
	public String getRequiredName() {
		return( getGenItemRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getGenItemRec().getRequiredName() != value ) {
			getGenItemRec().setRequiredName( value );
		}
	}

	@Override
	public short getRequiredToolSetId() {
		return( getGenItemRec().getRequiredToolSetId() );
	}

	@Override
	public Short getOptionalScopeDefId() {
		return( getGenItemRec().getOptionalScopeDefId() );
	}

	@Override
	public short getRequiredGenDefId() {
		return( getGenItemRec().getRequiredGenDefId() );
	}

	@Override
	public Long getOptionalGelExecutableTenantId() {
		return( getGenItemRec().getOptionalGelExecutableTenantId() );
	}

	@Override
	public void setOptionalGelExecutableTenantId( Long value ) {
		if( getGenItemRec().getOptionalGelExecutableTenantId() != value ) {
			getGenItemRec().setOptionalGelExecutableTenantId( value );
			requiredOwnerTenant = null;
			requiredContainerCartridge = null;
			requiredLookupRuleType = null;
			requiredLookupToolSet = null;
			optionalLookupScopeDef = null;
			requiredLookupGenDef = null;
			optionalComponentsGelExec = null;
			optionalLookupProbe = null;
		}
	}

	@Override
	public Long getOptionalGelExecutableGelCacheId() {
		return( getGenItemRec().getOptionalGelExecutableGelCacheId() );
	}

	@Override
	public void setOptionalGelExecutableGelCacheId( Long value ) {
		if( getGenItemRec().getOptionalGelExecutableGelCacheId() != value ) {
			getGenItemRec().setOptionalGelExecutableGelCacheId( value );
			requiredOwnerTenant = null;
			requiredContainerCartridge = null;
			requiredLookupRuleType = null;
			requiredLookupToolSet = null;
			optionalLookupScopeDef = null;
			requiredLookupGenDef = null;
			optionalComponentsGelExec = null;
			optionalLookupProbe = null;
		}
	}

	@Override
	public Long getOptionalGelExecutableId() {
		return( getGenItemRec().getOptionalGelExecutableId() );
	}

	@Override
	public void setOptionalGelExecutableId( Long value ) {
		if( getGenItemRec().getOptionalGelExecutableId() != value ) {
			getGenItemRec().setOptionalGelExecutableId( value );
			requiredOwnerTenant = null;
			requiredContainerCartridge = null;
			requiredLookupRuleType = null;
			requiredLookupToolSet = null;
			optionalLookupScopeDef = null;
			requiredLookupGenDef = null;
			optionalComponentsGelExec = null;
			optionalLookupProbe = null;
		}
	}

	@Override
	public Long getOptionalProbeTenantId() {
		return( getGenItemRec().getOptionalProbeTenantId() );
	}

	@Override
	public Long getOptionalProbeCartridgeId() {
		return( getGenItemRec().getOptionalProbeCartridgeId() );
	}

	@Override
	public Long getOptionalProbeGenItemId() {
		return( getGenItemRec().getOptionalProbeGenItemId() );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( forceRead || ( requiredOwnerTenant == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbTenantObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredOwnerTenant = obj;
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public void setRequiredOwnerTenant( IGiKbTenantObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			requiredOwnerTenant = value;
			getGenItemRec().setRequiredOwnerTenant(value.getTenantRec());
		}
		requiredOwnerTenant = value;
	}

	@Override
	public IGiKbRuleCartObj getRequiredContainerCartridge() {
		return( getRequiredContainerCartridge( false ) );
	}

	@Override
	public IGiKbRuleCartObj getRequiredContainerCartridge( boolean forceRead ) {
		if( forceRead || ( requiredContainerCartridge == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbRuleCartObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getRuleCartTableObj().readRuleCartByIdIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredCartridgeId() );
				requiredContainerCartridge = obj;
				if( obj != null ) {
					requiredContainerCartridge = obj;
				}
			}
		}
		return( requiredContainerCartridge );
	}

	@Override
	public void setRequiredContainerCartridge( IGiKbRuleCartObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			requiredContainerCartridge = value;
			getGenItemRec().setRequiredContainerCartridge(value.getRuleCartRec());
		}
		requiredContainerCartridge = value;
	}

	@Override
	public IGiKbRuleTypeObj getRequiredLookupRuleType() {
		return( getRequiredLookupRuleType( false ) );
	}

	@Override
	public IGiKbRuleTypeObj getRequiredLookupRuleType( boolean forceRead ) {
		if( forceRead || ( requiredLookupRuleType == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbRuleTypeObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getRuleTypeTableObj().readRuleTypeByIdIdx( getGenItemRec().getRequiredRuleTypeId() );
				requiredLookupRuleType = obj;
			}
		}
		return( requiredLookupRuleType );
	}

	@Override
	public void setRequiredLookupRuleType( IGiKbRuleTypeObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			requiredLookupRuleType = value;
			getGenItemRec().setRequiredLookupRuleType(value.getRuleTypeRec());
		}
		else {
			requiredLookupRuleType = null;
			getGenItemRec().setRequiredLookupRuleType((IGiKbRuleType)null);
		}
		requiredLookupRuleType = value;
	}

	@Override
	public IGiKbToolSetObj getRequiredLookupToolSet() {
		return( getRequiredLookupToolSet( false ) );
	}

	@Override
	public IGiKbToolSetObj getRequiredLookupToolSet( boolean forceRead ) {
		if( forceRead || ( requiredLookupToolSet == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbToolSetObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getToolSetTableObj().readToolSetByIdIdx( getGenItemRec().getRequiredToolSetId() );
				requiredLookupToolSet = obj;
			}
		}
		return( requiredLookupToolSet );
	}

	@Override
	public void setRequiredLookupToolSet( IGiKbToolSetObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			requiredLookupToolSet = value;
			getGenItemRec().setRequiredLookupToolSet(value.getToolSetRec());
		}
		else {
			requiredLookupToolSet = null;
			getGenItemRec().setRequiredLookupToolSet((IGiKbToolSet)null);
		}
		requiredLookupToolSet = value;
	}

	@Override
	public IGiKbDefClassObj getOptionalLookupScopeDef() {
		return( getOptionalLookupScopeDef( false ) );
	}

	@Override
	public IGiKbDefClassObj getOptionalLookupScopeDef( boolean forceRead ) {
		if( forceRead || ( optionalLookupScopeDef == null ) ) {
			boolean anyMissing = false;
			if( getGenItemRec().getOptionalScopeDefId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbDefClassObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemRec().getOptionalScopeDefId() );
				optionalLookupScopeDef = obj;
			}
		}
		return( optionalLookupScopeDef );
	}

	@Override
	public void setOptionalLookupScopeDef( IGiKbDefClassObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			optionalLookupScopeDef = value;
			getGenItemRec().setOptionalLookupScopeDef(value.getDefClassRec());
		}
		else {
			optionalLookupScopeDef = null;
			getGenItemRec().setOptionalLookupScopeDef((IGiKbDefClass)null);
		}
		optionalLookupScopeDef = value;
	}

	@Override
	public IGiKbDefClassObj getRequiredLookupGenDef() {
		return( getRequiredLookupGenDef( false ) );
	}

	@Override
	public IGiKbDefClassObj getRequiredLookupGenDef( boolean forceRead ) {
		if( forceRead || ( requiredLookupGenDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbDefClassObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemRec().getRequiredGenDefId() );
				requiredLookupGenDef = obj;
			}
		}
		return( requiredLookupGenDef );
	}

	@Override
	public void setRequiredLookupGenDef( IGiKbDefClassObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			requiredLookupGenDef = value;
			getGenItemRec().setRequiredLookupGenDef(value.getDefClassRec());
		}
		else {
			requiredLookupGenDef = null;
			getGenItemRec().setRequiredLookupGenDef((IGiKbDefClass)null);
		}
		requiredLookupGenDef = value;
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsGelExec() {
		return( getOptionalComponentsGelExec( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsGelExec( boolean forceRead ) {
		if( forceRead || ( optionalComponentsGelExec == null ) ) {
			boolean anyMissing = false;
			if( getGenItemRec().getOptionalGelExecutableTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenItemRec().getOptionalGelExecutableGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenItemRec().getOptionalGelExecutableId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenItemRec().getOptionalGelExecutableTenantId(),
					getGenItemRec().getOptionalGelExecutableGelCacheId(),
					getGenItemRec().getOptionalGelExecutableId() );
				optionalComponentsGelExec = obj;
			}
		}
		return( optionalComponentsGelExec );
	}

	@Override
	public IGiKbGenItemObj getOptionalLookupProbe() {
		return( getOptionalLookupProbe( false ) );
	}

	@Override
	public IGiKbGenItemObj getOptionalLookupProbe( boolean forceRead ) {
		if( forceRead || ( optionalLookupProbe == null ) ) {
			boolean anyMissing = false;
			if( getGenItemRec().getOptionalProbeTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenItemRec().getOptionalProbeCartridgeId() == null ) {
				anyMissing = true;
			}
			if( getGenItemRec().getOptionalProbeGenItemId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGenItemObj obj = ((IGiKbSchemaObj)getOrigAsGenItem().getSchema()).getGenItemTableObj().readGenItemByItemIdIdx( getGenItemRec().getOptionalProbeTenantId(),
					getGenItemRec().getOptionalProbeCartridgeId(),
					getGenItemRec().getOptionalProbeGenItemId() );
				optionalLookupProbe = obj;
			}
		}
		return( optionalLookupProbe );
	}

	@Override
	public void setOptionalLookupProbe( IGiKbGenItemObj value ) {
		if( rec == null ) {
			getGenItemRec();
		}
		if( value != null ) {
			optionalLookupProbe = value;
			getGenItemRec().setOptionalLookupProbe(value.getGenItemRec());
		}
		else {
			optionalLookupProbe = null;
			getGenItemRec().setOptionalLookupProbe((IGiKbGenItem)null);
		}
		optionalLookupProbe = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredCartridgeId(getPKey().getRequiredCartridgeId());
			rec.getPKey().setRequiredItemId(getPKey().getRequiredItemId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredCartridgeId(rec.getPKey().getRequiredCartridgeId());
			getPKey().setRequiredItemId(rec.getPKey().getRequiredItemId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGenItem origRec = getOrigAsGenItem().getGenItemRec();
		IGiKbGenItem myRec = getGenItemRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGenItem origRec = getOrigAsGenItem().getGenItemRec();
		IGiKbGenItem myRec = getGenItemRec();
		myRec.set( origRec );
	}
}
