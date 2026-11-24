// Description: Java 25 edit object instance implementation for GiKb GenItem.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
