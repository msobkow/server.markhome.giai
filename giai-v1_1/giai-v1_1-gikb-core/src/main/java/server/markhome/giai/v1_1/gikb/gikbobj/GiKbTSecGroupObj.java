// Description: Java 25 base object instance implementation for TSecGroup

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

public class GiKbTSecGroupObj
	implements IGiKbTSecGroupObj
{
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected boolean isNew;
	protected IGiKbTSecGroupEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbTSecGroupPKey pKey;
	protected IGiKbTSecGroup rec;
	protected IGiKbTenantObj requiredContainerTenant;
	protected List<IGiKbTSecGrpIncObj> optionalComponentsInclude;
	protected List<IGiKbTSecGrpMembObj> optionalComponentsMember;
	protected List<IGiKbTSecGrpIncObj> requiredChildrenIncByGroup;

	public GiKbTSecGroupObj() {
		isNew = true;
		requiredContainerTenant = null;
	}

	public GiKbTSecGroupObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredContainerTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getTSecGroupTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "TSecGroup" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbTenantObj scope = getRequiredContainerTenant();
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
	public IGiKbTSecGroupObj realise() {
		IGiKbTSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().realiseTSecGroup(
			(IGiKbTSecGroupObj)this );
		return( (IGiKbTSecGroupObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().reallyDeepDisposeTSecGroup( (IGiKbTSecGroupObj)this );
	}

	@Override
	public IGiKbTSecGroupObj read() {
		IGiKbTSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().readTSecGroupByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(), false );
		return( (IGiKbTSecGroupObj)retobj );
	}

	@Override
	public IGiKbTSecGroupObj read( boolean forceRead ) {
		IGiKbTSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().readTSecGroupByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(), forceRead );
		return( (IGiKbTSecGroupObj)retobj );
	}

	@Override
	public IGiKbTSecGroupTableObj getTSecGroupTable() {
		return( ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj() );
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
	public IGiKbTSecGroup getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableTSecGroup().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredTSecGroupId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbTSecGroup value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbTSecGroup ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbTSecGroupRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredContainerTenant = null;
	}

	@Override
	public IGiKbTSecGroup getTSecGroupRec() {
		return( (IGiKbTSecGroup)getRec() );
	}

	@Override
	public IGiKbTSecGroupPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbTSecGroupPKey value ) {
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
	public IGiKbTSecGroupEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbTSecGroupObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbTSecGroupObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().lockTSecGroup( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getTSecGroupTableObj().newEditInstance( lockobj );
		return( (IGiKbTSecGroupEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbTSecGroupEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbTSecGroupEditObj getEditAsTSecGroup() {
		return( (IGiKbTSecGroupEditObj)edit );
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbTSecGroup rec = getRec();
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
			IGiKbTSecGroup rec = getRec();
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
	public int getRequiredTSecGroupId() {
		return( getPKey().getRequiredTSecGroupId() );
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant() {
		return( getRequiredContainerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant( boolean forceRead ) {
		if( ( requiredContainerTenant == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerTenant = ((IGiKbSchemaObj)getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId(), forceRead );
			}
		}
		return( requiredContainerTenant );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude() {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead ) {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalComponentsMember() {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalComponentsMember( boolean forceRead ) {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByGroupIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup() {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIncludeIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead ) {
		List<IGiKbTSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpIncTableObj().readTSecGrpIncByIncludeIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredTSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public String getRequiredName() {
		return( getTSecGroupRec().getRequiredName() );
	}

	@Override
	public boolean getRequiredIsVisible() {
		return( getTSecGroupRec().getRequiredIsVisible() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredTSecGroupId(getPKey().getRequiredTSecGroupId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredTSecGroupId(rec.getPKey().getRequiredTSecGroupId());
		}
	}
}
