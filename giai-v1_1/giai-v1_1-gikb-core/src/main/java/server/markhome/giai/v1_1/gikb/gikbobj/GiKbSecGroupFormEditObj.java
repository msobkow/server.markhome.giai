// Description: Java 25 edit object instance implementation for GiKb SecGroupForm.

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

public class GiKbSecGroupFormEditObj
	implements IGiKbSecGroupFormEditObj
{
	protected IGiKbSecGroupFormObj orig;
	protected IGiKbSecGroupForm rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbClusterObj requiredOwnerCluster;
	protected IGiKbSecGroupObj requiredContainerGroup;
	protected IGiKbSecAppObj requiredParentApp;
	protected IGiKbSecFormObj requiredParentForm;

	public GiKbSecGroupFormEditObj( IGiKbSecGroupFormObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecGroupForm origRec = orig.getRec();
		rec.set( origRec );
		requiredOwnerCluster = null;
		requiredContainerGroup = null;
		requiredParentApp = null;
		requiredParentForm = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecGroupForm rec = getRec();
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
			IGiKbSecGroupForm rec = getRec();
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
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecGroupFormTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecGroupForm" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbSecGroupObj scope = getRequiredContainerGroup();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredSecGroupFormId();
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
	public IGiKbSecGroupFormObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecGroupFormObj retobj = getSchema().getSecGroupFormTableObj().realiseSecGroupForm( (IGiKbSecGroupFormObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecGroupForm().forget();
	}

	@Override
	public IGiKbSecGroupFormObj read() {
		IGiKbSecGroupFormObj retval = getOrigAsSecGroupForm().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupFormObj read( boolean forceRead ) {
		IGiKbSecGroupFormObj retval = getOrigAsSecGroupForm().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecGroupFormObj create() {
		copyRecToOrig();
		IGiKbSecGroupFormObj retobj = ((IGiKbSchemaObj)getOrigAsSecGroupForm().getSchema()).getSecGroupFormTableObj().createSecGroupForm( getOrigAsSecGroupForm() );
		if( retobj == getOrigAsSecGroupForm() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecGroupFormEditObj update() {
		getSchema().getSecGroupFormTableObj().updateSecGroupForm( (IGiKbSecGroupFormObj)this );
		return( null );
	}

	@Override
	public GiKbSecGroupFormEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecGroupFormTableObj().deleteSecGroupForm( getOrigAsSecGroupForm() );
		return( null );
	}

	@Override
	public IGiKbSecGroupFormTableObj getSecGroupFormTable() {
		return( orig.getSchema().getSecGroupFormTableObj() );
	}

	@Override
	public IGiKbSecGroupFormEditObj getEdit() {
		return( (IGiKbSecGroupFormEditObj)this );
	}

	@Override
	public IGiKbSecGroupFormEditObj getEditAsSecGroupForm() {
		return( (IGiKbSecGroupFormEditObj)this );
	}

	@Override
	public IGiKbSecGroupFormEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecGroupFormObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecGroupFormObj getOrigAsSecGroupForm() {
		return( (IGiKbSecGroupFormObj)orig );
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
	public IGiKbSecGroupForm getRec() {
		if( rec == null ) {
			rec = getOrigAsSecGroupForm().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecGroupForm().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecGroupForm value ) {
		if( rec != value ) {
			rec = value;
			requiredOwnerCluster = null;
			requiredContainerGroup = null;
			requiredParentApp = null;
			requiredParentForm = null;
		}
	}

	@Override
	public IGiKbSecGroupForm getSecGroupFormRec() {
		return( (IGiKbSecGroupForm)getRec() );
	}

	@Override
	public IGiKbSecGroupFormPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbSecGroupFormPKey value ) {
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
	public long getRequiredSecGroupFormId() {
		return( getPKey().getRequiredSecGroupFormId() );
	}

	@Override
	public void setRequiredSecGroupFormId(long value) {
		if ((getPKey().getRequiredSecGroupFormId() != value ) || ( getSecGroupFormRec().getRequiredSecGroupFormId() != value )) {
			getPKey().setRequiredSecGroupFormId(value);
			getSecGroupFormRec().setRequiredSecGroupFormId( value );
		}
	}

	@Override
	public int getRequiredSecGroupId() {
		return( getSecGroupFormRec().getRequiredSecGroupId() );
	}

	@Override
	public int getRequiredSecAppId() {
		return( getSecGroupFormRec().getRequiredSecAppId() );
	}

	@Override
	public int getRequiredSecFormId() {
		return( getSecGroupFormRec().getRequiredSecFormId() );
	}

	@Override
	public IGiKbClusterObj getRequiredOwnerCluster() {
		return( getRequiredOwnerCluster( false ) );
	}

	@Override
	public IGiKbClusterObj getRequiredOwnerCluster( boolean forceRead ) {
		if( forceRead || ( requiredOwnerCluster == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbClusterObj obj = ((IGiKbSchemaObj)getOrigAsSecGroupForm().getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId() );
				requiredOwnerCluster = obj;
			}
		}
		return( requiredOwnerCluster );
	}

	@Override
	public void setRequiredOwnerCluster( IGiKbClusterObj value ) {
		if( rec == null ) {
			getSecGroupFormRec();
		}
		if( value != null ) {
			requiredOwnerCluster = value;
			getSecGroupFormRec().setRequiredOwnerCluster(value.getClusterRec());
		}
		requiredOwnerCluster = value;
	}

	@Override
	public IGiKbSecGroupObj getRequiredContainerGroup() {
		return( getRequiredContainerGroup( false ) );
	}

	@Override
	public IGiKbSecGroupObj getRequiredContainerGroup( boolean forceRead ) {
		if( forceRead || ( requiredContainerGroup == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbSecGroupObj obj = ((IGiKbSchemaObj)getOrigAsSecGroupForm().getSchema()).getSecGroupTableObj().readSecGroupByIdIdx( getPKey().getRequiredClusterId(),
					getSecGroupFormRec().getRequiredSecGroupId() );
				requiredContainerGroup = obj;
				if( obj != null ) {
					requiredContainerGroup = obj;
				}
			}
		}
		return( requiredContainerGroup );
	}

	@Override
	public void setRequiredContainerGroup( IGiKbSecGroupObj value ) {
		if( rec == null ) {
			getSecGroupFormRec();
		}
		if( value != null ) {
			requiredContainerGroup = value;
			getSecGroupFormRec().setRequiredContainerGroup(value.getSecGroupRec());
		}
		requiredContainerGroup = value;
	}

	@Override
	public IGiKbSecAppObj getRequiredParentApp() {
		return( getRequiredParentApp( false ) );
	}

	@Override
	public IGiKbSecAppObj getRequiredParentApp( boolean forceRead ) {
		if( forceRead || ( requiredParentApp == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbSecAppObj obj = ((IGiKbSchemaObj)getOrigAsSecGroupForm().getSchema()).getSecAppTableObj().readSecAppByIdIdx( getPKey().getRequiredClusterId(),
					getSecGroupFormRec().getRequiredSecAppId() );
				requiredParentApp = obj;
			}
		}
		return( requiredParentApp );
	}

	@Override
	public void setRequiredParentApp( IGiKbSecAppObj value ) {
		if( rec == null ) {
			getSecGroupFormRec();
		}
		if( value != null ) {
			requiredParentApp = value;
			getSecGroupFormRec().setRequiredParentApp(value.getSecAppRec());
		}
		else {
			requiredParentApp = null;
			getSecGroupFormRec().setRequiredParentApp((IGiKbSecApp)null);
		}
		requiredParentApp = value;
	}

	@Override
	public IGiKbSecFormObj getRequiredParentForm() {
		return( getRequiredParentForm( false ) );
	}

	@Override
	public IGiKbSecFormObj getRequiredParentForm( boolean forceRead ) {
		if( forceRead || ( requiredParentForm == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbSecFormObj obj = ((IGiKbSchemaObj)getOrigAsSecGroupForm().getSchema()).getSecFormTableObj().readSecFormByIdIdx( getPKey().getRequiredClusterId(),
					getSecGroupFormRec().getRequiredSecFormId() );
				requiredParentForm = obj;
			}
		}
		return( requiredParentForm );
	}

	@Override
	public void setRequiredParentForm( IGiKbSecFormObj value ) {
		if( rec == null ) {
			getSecGroupFormRec();
		}
		if( value != null ) {
			requiredParentForm = value;
			getSecGroupFormRec().setRequiredParentForm(value.getSecFormRec());
		}
		else {
			requiredParentForm = null;
			getSecGroupFormRec().setRequiredParentForm((IGiKbSecForm)null);
		}
		requiredParentForm = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredSecGroupFormId(getPKey().getRequiredSecGroupFormId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredSecGroupFormId(rec.getPKey().getRequiredSecGroupFormId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbSecGroupForm origRec = getOrigAsSecGroupForm().getSecGroupFormRec();
		IGiKbSecGroupForm myRec = getSecGroupFormRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecGroupForm origRec = getOrigAsSecGroupForm().getSecGroupFormRec();
		IGiKbSecGroupForm myRec = getSecGroupFormRec();
		myRec.set( origRec );
	}
}
