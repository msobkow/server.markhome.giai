// Description: Java 25 base object instance implementation for GenItem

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

public class GiKbGenItemObj
	implements IGiKbGenItemObj
{
	protected boolean isNew;
	protected IGiKbGenItemEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbGenItemPKey pKey;
	protected IGiKbGenItem rec;
	protected IGiKbTenantObj requiredOwnerTenant;
	protected IGiKbRuleCartObj requiredContainerCartridge;
	protected IGiKbRuleTypeObj requiredLookupRuleType;
	protected IGiKbToolSetObj requiredLookupToolSet;
	protected IGiKbDefClassObj optionalLookupScopeDef;
	protected IGiKbDefClassObj requiredLookupGenDef;
	protected IGiKbGelExecutableObj optionalComponentsGelExec;
	protected IGiKbGenItemObj optionalLookupProbe;

	public GiKbGenItemObj() {
		isNew = true;
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	public GiKbGenItemObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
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
		return( ((IGiKbSchemaObj)schema).getGenItemTableObj().getClassCode() );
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
		IGiKbGenItemObj retobj = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().realiseGenItem(
			(IGiKbGenItemObj)this );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGenItemTableObj().reallyDeepDisposeGenItem( (IGiKbGenItemObj)this );
	}

	@Override
	public IGiKbGenItemObj read() {
		IGiKbGenItemObj retobj = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().readGenItemByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), false );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenItemObj read( boolean forceRead ) {
		IGiKbGenItemObj retobj = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().readGenItemByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), forceRead );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenItemTableObj getGenItemTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGenItemTableObj() );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = value;
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGenItem().readDerivedByItemIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredCartridgeId(),
						getPKey().getRequiredItemId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGenItem ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGenItemRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	@Override
	public IGiKbGenItem getGenItemRec() {
		return( (IGiKbGenItem)getRec() );
	}

	@Override
	public IGiKbGenItemPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbGenItemPKey value ) {
		if( pKey != value ) {
			pKey = value;
			copyPKeyToRec();
		}
	}

	@Override
	public boolean getIsNew() {
		return( isNew );
	}

	@Override
	public void setIsNew( boolean value ) {
		isNew = value;
	}

	@Override
	public IGiKbGenItemEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGenItemObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGenItemObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().lockGenItem( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().newEditInstance( lockobj );
		return( (IGiKbGenItemEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbGenItemEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbGenItemEditObj getEditAsGenItem() {
		return( (IGiKbGenItemEditObj)edit );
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
	public IGiKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( ( requiredOwnerTenant == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredOwnerTenant = ((IGiKbSchemaObj)getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId(), forceRead );
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public IGiKbRuleCartObj getRequiredContainerCartridge() {
		return( getRequiredContainerCartridge( false ) );
	}

	@Override
	public IGiKbRuleCartObj getRequiredContainerCartridge( boolean forceRead ) {
		if( ( requiredContainerCartridge == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerCartridge = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().readRuleCartByIdIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredCartridgeId(), forceRead );
			}
		}
		return( requiredContainerCartridge );
	}

	@Override
	public IGiKbRuleTypeObj getRequiredLookupRuleType() {
		return( getRequiredLookupRuleType( false ) );
	}

	@Override
	public IGiKbRuleTypeObj getRequiredLookupRuleType( boolean forceRead ) {
		if( ( requiredLookupRuleType == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupRuleType = ((IGiKbSchemaObj)getSchema()).getRuleTypeTableObj().readRuleTypeByIdIdx( getGenItemRec().getRequiredRuleTypeId(), forceRead );
			}
		}
		return( requiredLookupRuleType );
	}

	@Override
	public IGiKbToolSetObj getRequiredLookupToolSet() {
		return( getRequiredLookupToolSet( false ) );
	}

	@Override
	public IGiKbToolSetObj getRequiredLookupToolSet( boolean forceRead ) {
		if( ( requiredLookupToolSet == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupToolSet = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().readToolSetByIdIdx( getGenItemRec().getRequiredToolSetId(), forceRead );
			}
		}
		return( requiredLookupToolSet );
	}

	@Override
	public IGiKbDefClassObj getOptionalLookupScopeDef() {
		return( getOptionalLookupScopeDef( false ) );
	}

	@Override
	public IGiKbDefClassObj getOptionalLookupScopeDef( boolean forceRead ) {
		if( ( optionalLookupScopeDef == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenItemRec().getOptionalScopeDefId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupScopeDef = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemRec().getOptionalScopeDefId(), forceRead );
			}
		}
		return( optionalLookupScopeDef );
	}

	@Override
	public IGiKbDefClassObj getRequiredLookupGenDef() {
		return( getRequiredLookupGenDef( false ) );
	}

	@Override
	public IGiKbDefClassObj getRequiredLookupGenDef( boolean forceRead ) {
		if( ( requiredLookupGenDef == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupGenDef = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemRec().getRequiredGenDefId(), forceRead );
			}
		}
		return( requiredLookupGenDef );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsGelExec() {
		return( getOptionalComponentsGelExec( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsGelExec( boolean forceRead ) {
		if( ( optionalComponentsGelExec == null ) || forceRead ) {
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
				optionalComponentsGelExec = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenItemRec().getOptionalGelExecutableTenantId(),
					getGenItemRec().getOptionalGelExecutableGelCacheId(),
					getGenItemRec().getOptionalGelExecutableId(), forceRead );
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
		if( ( optionalLookupProbe == null ) || forceRead ) {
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
				optionalLookupProbe = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().readGenItemByItemIdIdx( getGenItemRec().getOptionalProbeTenantId(),
					getGenItemRec().getOptionalProbeCartridgeId(),
					getGenItemRec().getOptionalProbeGenItemId(), forceRead );
			}
		}
		return( optionalLookupProbe );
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
	public Long getOptionalGelExecutableGelCacheId() {
		return( getGenItemRec().getOptionalGelExecutableGelCacheId() );
	}

	@Override
	public Long getOptionalGelExecutableId() {
		return( getGenItemRec().getOptionalGelExecutableId() );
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
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredCartridgeId(getPKey().getRequiredCartridgeId());
			rec.getPKey().setRequiredItemId(getPKey().getRequiredItemId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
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
}
