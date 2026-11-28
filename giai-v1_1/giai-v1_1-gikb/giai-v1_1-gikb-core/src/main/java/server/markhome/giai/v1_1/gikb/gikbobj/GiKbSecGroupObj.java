// Description: Java 25 base object instance implementation for SecGroup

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

public class GiKbSecGroupObj
	implements IGiKbSecGroupObj
{
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected boolean isNew;
	protected IGiKbSecGroupEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbSecGroupPKey pKey;
	protected IGiKbSecGroup rec;
	protected IGiKbClusterObj requiredContainerCluster;
	protected List<IGiKbSecGrpIncObj> optionalComponentsInclude;
	protected List<IGiKbSecGrpMembObj> optionalComponentsMember;
	protected List<IGiKbSecGrpIncObj> requiredChildrenIncByGroup;
	protected List<IGiKbSecGroupFormObj> optionalComponentsForm;

	public GiKbSecGroupObj() {
		isNew = true;
		requiredContainerCluster = null;
	}

	public GiKbSecGroupObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredContainerCluster = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getSecGroupTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecGroup" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbClusterObj scope = getRequiredContainerCluster();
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
	public IGiKbSecGroupObj realise() {
		IGiKbSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().realiseSecGroup(
			(IGiKbSecGroupObj)this );
		return( (IGiKbSecGroupObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().reallyDeepDisposeSecGroup( (IGiKbSecGroupObj)this );
	}

	@Override
	public IGiKbSecGroupObj read() {
		IGiKbSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().readSecGroupByIdIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(), false );
		return( (IGiKbSecGroupObj)retobj );
	}

	@Override
	public IGiKbSecGroupObj read( boolean forceRead ) {
		IGiKbSecGroupObj retobj = ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().readSecGroupByIdIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(), forceRead );
		return( (IGiKbSecGroupObj)retobj );
	}

	@Override
	public IGiKbSecGroupTableObj getSecGroupTable() {
		return( ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj() );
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
	public IGiKbSecGroup getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableSecGroup().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredClusterId(),
						getPKey().getRequiredSecGroupId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecGroup value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbSecGroup ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbSecGroupRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredContainerCluster = null;
	}

	@Override
	public IGiKbSecGroup getSecGroupRec() {
		return( (IGiKbSecGroup)getRec() );
	}

	@Override
	public IGiKbSecGroupPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbSecGroupPKey value ) {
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
	public IGiKbSecGroupEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbSecGroupObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbSecGroupObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().lockSecGroup( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getSecGroupTableObj().newEditInstance( lockobj );
		return( (IGiKbSecGroupEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbSecGroupEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbSecGroupEditObj getEditAsSecGroup() {
		return( (IGiKbSecGroupEditObj)edit );
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecGroup rec = getRec();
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
			IGiKbSecGroup rec = getRec();
			updatedBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public long getRequiredClusterId() {
		return( getPKey().getRequiredClusterId() );
	}

	@Override
	public int getRequiredSecGroupId() {
		return( getPKey().getRequiredSecGroupId() );
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster() {
		return( getRequiredContainerCluster( false ) );
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster( boolean forceRead ) {
		if( ( requiredContainerCluster == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerCluster = ((IGiKbSchemaObj)getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId(), forceRead );
			}
		}
		return( requiredContainerCluster );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getOptionalComponentsInclude() {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead ) {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalComponentsMember() {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalComponentsMember( boolean forceRead ) {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getRequiredChildrenIncByGroup() {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByIncludeIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead ) {
		List<IGiKbSecGrpIncObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpIncTableObj().readSecGrpIncByIncludeIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGroupFormObj> getOptionalComponentsForm() {
		List<IGiKbSecGroupFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGroupFormTableObj().readSecGroupFormByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGroupFormObj> getOptionalComponentsForm( boolean forceRead ) {
		List<IGiKbSecGroupFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGroupFormTableObj().readSecGroupFormByGroupIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecGroupId(),
			forceRead );
		return( retval );
	}

	@Override
	public String getRequiredName() {
		return( getSecGroupRec().getRequiredName() );
	}

	@Override
	public boolean getRequiredIsVisible() {
		return( getSecGroupRec().getRequiredIsVisible() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredSecGroupId(getPKey().getRequiredSecGroupId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredSecGroupId(rec.getPKey().getRequiredSecGroupId());
		}
	}
}
