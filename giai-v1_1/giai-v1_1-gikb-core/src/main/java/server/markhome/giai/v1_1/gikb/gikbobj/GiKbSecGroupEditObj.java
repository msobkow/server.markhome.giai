// Description: Java 25 edit object instance implementation for GiKb SecGroup.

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

public class GiKbSecGroupEditObj
	implements IGiKbSecGroupEditObj
{
	protected IGiKbSecGroupObj orig;
	protected IGiKbSecGroup rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbClusterObj requiredContainerCluster;
	protected List<IGiKbSecGrpIncObj> optionalComponentsInclude;
	protected List<IGiKbSecGrpMembObj> optionalComponentsMember;
	protected List<IGiKbSecGrpIncObj> requiredChildrenIncByGroup;
	protected List<IGiKbSecGroupFormObj> optionalComponentsForm;

	public GiKbSecGroupEditObj( IGiKbSecGroupObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecGroup origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerCluster = null;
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
	public void setCreatedBy( IGiKbSecUserObj value ) {
		createdBy = value;
		if( value != null ) {
			getRec().setCreatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		getRec().setCreatedAt( value );
	}

	@Override
	public void setUpdatedBy( IGiKbSecUserObj value ) {
		updatedBy = value;
		if( value != null ) {
			getRec().setUpdatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		getRec().setUpdatedAt( value );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecGroupTableObj().getClassCode() );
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
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecGroupObj retobj = getSchema().getSecGroupTableObj().realiseSecGroup( (IGiKbSecGroupObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecGroup().forget();
	}

	@Override
	public IGiKbSecGroupObj read() {
		IGiKbSecGroupObj retval = getOrigAsSecGroup().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupObj read( boolean forceRead ) {
		IGiKbSecGroupObj retval = getOrigAsSecGroup().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupObj create() {
		copyRecToOrig();
		IGiKbSecGroupObj retobj = ((IGiKbSchemaObj)getOrigAsSecGroup().getSchema()).getSecGroupTableObj().createSecGroup( getOrigAsSecGroup() );
		if( retobj == getOrigAsSecGroup() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecGroupEditObj update() {
		getSchema().getSecGroupTableObj().updateSecGroup( (IGiKbSecGroupObj)this );
		return( null );
	}

	@Override
	public GiKbSecGroupEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecGroupTableObj().deleteSecGroup( getOrigAsSecGroup() );
		return( null );
	}

	@Override
	public IGiKbSecGroupTableObj getSecGroupTable() {
		return( orig.getSchema().getSecGroupTableObj() );
	}

	@Override
	public IGiKbSecGroupEditObj getEdit() {
		return( (IGiKbSecGroupEditObj)this );
	}

	@Override
	public IGiKbSecGroupEditObj getEditAsSecGroup() {
		return( (IGiKbSecGroupEditObj)this );
	}

	@Override
	public IGiKbSecGroupEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecGroupObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecGroupObj getOrigAsSecGroup() {
		return( (IGiKbSecGroupObj)orig );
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
	public IGiKbSecGroup getRec() {
		if( rec == null ) {
			rec = getOrigAsSecGroup().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecGroup value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerCluster = null;
		}
	}

	@Override
	public IGiKbSecGroup getSecGroupRec() {
		return( (IGiKbSecGroup)getRec() );
	}

	@Override
	public IGiKbSecGroupPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbSecGroupPKey value ) {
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
	public long getRequiredClusterId() {
		return( getPKey().getRequiredClusterId() );
	}

	@Override
	public int getRequiredSecGroupId() {
		return( getPKey().getRequiredSecGroupId() );
	}

	@Override
	public void setRequiredSecGroupId(int value) {
		if ((getPKey().getRequiredSecGroupId() != value ) || ( getSecGroupRec().getRequiredSecGroupId() != value )) {
			getPKey().setRequiredSecGroupId(value);
			getSecGroupRec().setRequiredSecGroupId( value );
			requiredContainerCluster = null;
			optionalComponentsInclude = null;
			optionalComponentsMember = null;
			requiredChildrenIncByGroup = null;
			optionalComponentsForm = null;
		}
	}

	@Override
	public String getRequiredName() {
		return( getSecGroupRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getSecGroupRec().getRequiredName() != value ) {
			getSecGroupRec().setRequiredName( value );
		}
	}

	@Override
	public boolean getRequiredIsVisible() {
		return( getSecGroupRec().getRequiredIsVisible() );
	}

	@Override
	public void setRequiredIsVisible( boolean value ) {
		if( getSecGroupRec().getRequiredIsVisible() != value ) {
			getSecGroupRec().setRequiredIsVisible( value );
		}
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster() {
		return( getRequiredContainerCluster( false ) );
	}

	@Override
	public IGiKbClusterObj getRequiredContainerCluster( boolean forceRead ) {
		if( forceRead || ( requiredContainerCluster == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbClusterObj obj = ((IGiKbSchemaObj)getOrigAsSecGroup().getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId() );
				requiredContainerCluster = obj;
				if( obj != null ) {
					requiredContainerCluster = obj;
				}
			}
		}
		return( requiredContainerCluster );
	}

	@Override
	public void setRequiredContainerCluster( IGiKbClusterObj value ) {
		if( rec == null ) {
			getSecGroupRec();
		}
		if( value != null ) {
			requiredContainerCluster = value;
			getSecGroupRec().setRequiredContainerCluster(value.getClusterRec());
		}
		requiredContainerCluster = value;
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
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredSecGroupId(getPKey().getRequiredSecGroupId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredSecGroupId(rec.getPKey().getRequiredSecGroupId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbSecGroup origRec = getOrigAsSecGroup().getSecGroupRec();
		IGiKbSecGroup myRec = getSecGroupRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecGroup origRec = getOrigAsSecGroup().getSecGroupRec();
		IGiKbSecGroup myRec = getSecGroupRec();
		myRec.set( origRec );
	}
}
