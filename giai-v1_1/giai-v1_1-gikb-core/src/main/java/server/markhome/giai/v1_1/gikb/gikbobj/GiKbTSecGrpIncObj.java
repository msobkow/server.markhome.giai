// Description: Java 25 base object instance implementation for TSecGrpInc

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

public class GiKbTSecGrpIncObj
	implements IGiKbTSecGrpIncObj
{
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected boolean isNew;
	protected IGiKbTSecGrpIncEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbTSecGrpIncPKey pKey;
	protected IGiKbTSecGrpInc rec;
	protected IGiKbTenantObj requiredOwnerTenant;
	protected IGiKbTSecGroupObj requiredContainerGroup;
	protected IGiKbTSecGroupObj requiredParentSubGroup;

	public GiKbTSecGrpIncObj() {
		isNew = true;
		requiredOwnerTenant = null;
		requiredContainerGroup = null;
		requiredParentSubGroup = null;
	}

	public GiKbTSecGrpIncObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredOwnerTenant = null;
		requiredContainerGroup = null;
		requiredParentSubGroup = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getTSecGrpIncTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "TSecGrpInc" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbTSecGroupObj scope = getRequiredContainerGroup();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredTSecGrpIncId();
		objName = Long.toString( val );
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
	public IGiKbTSecGrpIncObj realise() {
		IGiKbTSecGrpIncObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().realiseTSecGrpInc(
			(IGiKbTSecGrpIncObj)this );
		return( (IGiKbTSecGrpIncObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().reallyDeepDisposeTSecGrpInc( (IGiKbTSecGrpIncObj)this );
	}

	@Override
	public IGiKbTSecGrpIncObj read() {
		IGiKbTSecGrpIncObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGrpIncId(), false );
		return( (IGiKbTSecGrpIncObj)retobj );
	}

	@Override
	public IGiKbTSecGrpIncObj read( boolean forceRead ) {
		IGiKbTSecGrpIncObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGrpIncId(), forceRead );
		return( (IGiKbTSecGrpIncObj)retobj );
	}

	@Override
	public IGiKbTSecGrpIncTableObj getTSecGrpIncTable() {
		return( ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj() );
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
	public IGiKbTSecGrpInc getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableTSecGrpInc().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredTSecGrpIncId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbTSecGrpInc value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbTSecGrpInc ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbTSecGrpIncRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGroup = null;
		requiredParentSubGroup = null;
	}

	@Override
	public IGiKbTSecGrpInc getTSecGrpIncRec() {
		return( (IGiKbTSecGrpInc)getRec() );
	}

	@Override
	public IGiKbTSecGrpIncPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbTSecGrpIncPKey value ) {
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
	public IGiKbTSecGrpIncEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbTSecGrpIncObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbTSecGrpIncObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().lockTSecGrpInc( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().newEditInstance( lockobj );
		return( (IGiKbTSecGrpIncEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbTSecGrpIncEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbTSecGrpIncEditObj getEditAsTSecGrpInc() {
		return( (IGiKbTSecGrpIncEditObj)edit );
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbTSecGrpInc rec = getRec();
			createdBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public IGiKbSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IGiKbTSecGrpInc rec = getRec();
			updatedBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredTSecGrpIncId() {
		return( getPKey().getRequiredTSecGrpIncId() );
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
	public IGiKbTSecGroupObj getRequiredContainerGroup() {
		return( getRequiredContainerGroup( false ) );
	}

	@Override
	public IGiKbTSecGroupObj getRequiredContainerGroup( boolean forceRead ) {
		if( ( requiredContainerGroup == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerGroup = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().readTSecGroupByIdIdx( getPKey().getRequiredTenantId(),
					getTSecGrpIncRec().getRequiredTSecGroupId(), forceRead );
			}
		}
		return( requiredContainerGroup );
	}

	@Override
	public IGiKbTSecGroupObj getRequiredParentSubGroup() {
		return( getRequiredParentSubGroup( false ) );
	}

	@Override
	public IGiKbTSecGroupObj getRequiredParentSubGroup( boolean forceRead ) {
		if( ( requiredParentSubGroup == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredParentSubGroup = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().readTSecGroupByIdIdx( getPKey().getRequiredTenantId(),
					getTSecGrpIncRec().getRequiredIncludeGroupId(), forceRead );
			}
		}
		return( requiredParentSubGroup );
	}

	@Override
	public int getRequiredTSecGroupId() {
		return( getTSecGrpIncRec().getRequiredTSecGroupId() );
	}

	@Override
	public int getRequiredIncludeGroupId() {
		return( getTSecGrpIncRec().getRequiredIncludeGroupId() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredTSecGrpIncId(getPKey().getRequiredTSecGrpIncId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredTSecGrpIncId(rec.getPKey().getRequiredTSecGrpIncId());
		}
	}
}
