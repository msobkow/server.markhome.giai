// Description: Java 25 edit object instance implementation for GiKb SecApp.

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

public class GiKbSecAppEditObj
	implements IGiKbSecAppEditObj
{
	protected IGiKbSecAppObj orig;
	protected IGiKbSecApp rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbClusterObj requiredContainerCluster;
	protected List<IGiKbSecFormObj> optionalComponentsForm;

	public GiKbSecAppEditObj( IGiKbSecAppObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecApp origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerCluster = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecApp rec = getRec();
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
			IGiKbSecApp rec = getRec();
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
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecAppTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecApp" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbClusterObj scope = getRequiredContainerCluster();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredJEEMountName();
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
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredJEEServletMapName");
				}
				String natNextName = nextName;
				subObj = ((IGiKbSchemaObj)getSchema()).getSecFormTableObj().readSecFormByUJEEServletIdx( getRequiredClusterId(),
				getRequiredSecAppId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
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
	public IGiKbSecAppObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecAppObj retobj = getSchema().getSecAppTableObj().realiseSecApp( (IGiKbSecAppObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecApp().forget();
	}

	@Override
	public IGiKbSecAppObj read() {
		IGiKbSecAppObj retval = getOrigAsSecApp().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecAppObj read( boolean forceRead ) {
		IGiKbSecAppObj retval = getOrigAsSecApp().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecAppObj create() {
		copyRecToOrig();
		IGiKbSecAppObj retobj = ((IGiKbSchemaObj)getOrigAsSecApp().getSchema()).getSecAppTableObj().createSecApp( getOrigAsSecApp() );
		if( retobj == getOrigAsSecApp() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecAppEditObj update() {
		getSchema().getSecAppTableObj().updateSecApp( (IGiKbSecAppObj)this );
		return( null );
	}

	@Override
	public GiKbSecAppEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecAppTableObj().deleteSecApp( getOrigAsSecApp() );
		return( null );
	}

	@Override
	public IGiKbSecAppTableObj getSecAppTable() {
		return( orig.getSchema().getSecAppTableObj() );
	}

	@Override
	public IGiKbSecAppEditObj getEdit() {
		return( (IGiKbSecAppEditObj)this );
	}

	@Override
	public IGiKbSecAppEditObj getEditAsSecApp() {
		return( (IGiKbSecAppEditObj)this );
	}

	@Override
	public IGiKbSecAppEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecAppObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecAppObj getOrigAsSecApp() {
		return( (IGiKbSecAppObj)orig );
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
	public IGiKbSecApp getRec() {
		if( rec == null ) {
			rec = getOrigAsSecApp().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecApp value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerCluster = null;
		}
	}

	@Override
	public IGiKbSecApp getSecAppRec() {
		return( (IGiKbSecApp)getRec() );
	}

	@Override
	public IGiKbSecAppPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbSecAppPKey value ) {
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
	public int getRequiredSecAppId() {
		return( getPKey().getRequiredSecAppId() );
	}

	@Override
	public void setRequiredSecAppId(int value) {
		if ((getPKey().getRequiredSecAppId() != value ) || ( getSecAppRec().getRequiredSecAppId() != value )) {
			getPKey().setRequiredSecAppId(value);
			getSecAppRec().setRequiredSecAppId( value );
			requiredContainerCluster = null;
			optionalComponentsForm = null;
		}
	}

	@Override
	public String getRequiredJEEMountName() {
		return( getSecAppRec().getRequiredJEEMountName() );
	}

	@Override
	public void setRequiredJEEMountName( String value ) {
		if( getSecAppRec().getRequiredJEEMountName() != value ) {
			getSecAppRec().setRequiredJEEMountName( value );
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
				IGiKbClusterObj obj = ((IGiKbSchemaObj)getOrigAsSecApp().getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId() );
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
			getSecAppRec();
		}
		if( value != null ) {
			requiredContainerCluster = value;
			getSecAppRec().setRequiredContainerCluster(value.getClusterRec());
		}
		requiredContainerCluster = value;
	}

	@Override
	public List<IGiKbSecFormObj> getOptionalComponentsForm() {
		List<IGiKbSecFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecFormTableObj().readSecFormBySecAppIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecAppId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecFormObj> getOptionalComponentsForm( boolean forceRead ) {
		List<IGiKbSecFormObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecFormTableObj().readSecFormBySecAppIdx( getPKey().getRequiredClusterId(),
			getPKey().getRequiredSecAppId(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredSecAppId(getPKey().getRequiredSecAppId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredSecAppId(rec.getPKey().getRequiredSecAppId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbSecApp origRec = getOrigAsSecApp().getSecAppRec();
		IGiKbSecApp myRec = getSecAppRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecApp origRec = getOrigAsSecApp().getSecAppRec();
		IGiKbSecApp myRec = getSecAppRec();
		myRec.set( origRec );
	}
}
