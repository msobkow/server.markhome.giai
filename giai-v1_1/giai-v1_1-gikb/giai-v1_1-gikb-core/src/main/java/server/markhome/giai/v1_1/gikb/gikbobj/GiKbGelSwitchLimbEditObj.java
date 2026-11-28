// Description: Java 25 edit object instance implementation for GiKb GelSwitchLimb.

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

public class GiKbGelSwitchLimbEditObj
	implements IGiKbGelSwitchLimbEditObj
{
	protected IGiKbGelSwitchLimbObj orig;
	protected IGiKbGelSwitchLimb rec;
	protected IGiKbGelSwitchObj requiredParentSwitch;
	protected IGiKbTenantObj requiredOwnerTenant;

	public GiKbGelSwitchLimbEditObj( IGiKbGelSwitchLimbObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbGelSwitchLimb origRec = orig.getRec();
		rec.set( origRec );
		requiredParentSwitch = null;
		requiredOwnerTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelSwitchLimbTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSwitchLimb" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredLimbName();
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
	public IGiKbGelSwitchLimbObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGelSwitchLimbObj retobj = getSchema().getGelSwitchLimbTableObj().realiseGelSwitchLimb( (IGiKbGelSwitchLimbObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelSwitchLimb().forget();
	}

	@Override
	public IGiKbGelSwitchLimbObj read() {
		IGiKbGelSwitchLimbObj retval = getOrigAsGelSwitchLimb().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelSwitchLimbObj read( boolean forceRead ) {
		IGiKbGelSwitchLimbObj retval = getOrigAsGelSwitchLimb().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelSwitchLimbObj create() {
		copyRecToOrig();
		IGiKbGelSwitchLimbObj retobj = ((IGiKbSchemaObj)getOrigAsGelSwitchLimb().getSchema()).getGelSwitchLimbTableObj().createGelSwitchLimb( getOrigAsGelSwitchLimb() );
		if( retobj == getOrigAsGelSwitchLimb() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelSwitchLimbEditObj update() {
		getSchema().getGelSwitchLimbTableObj().updateGelSwitchLimb( (IGiKbGelSwitchLimbObj)this );
		return( null );
	}

	@Override
	public GiKbGelSwitchLimbEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelSwitchLimbTableObj().deleteGelSwitchLimb( getOrigAsGelSwitchLimb() );
		return( null );
	}

	@Override
	public IGiKbGelSwitchLimbTableObj getGelSwitchLimbTable() {
		return( orig.getSchema().getGelSwitchLimbTableObj() );
	}

	@Override
	public IGiKbGelSwitchLimbEditObj getEdit() {
		return( (IGiKbGelSwitchLimbEditObj)this );
	}

	@Override
	public IGiKbGelSwitchLimbEditObj getEditAsGelSwitchLimb() {
		return( (IGiKbGelSwitchLimbEditObj)this );
	}

	@Override
	public IGiKbGelSwitchLimbEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbGelSwitchLimbObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbGelSwitchLimbObj getOrigAsGelSwitchLimb() {
		return( (IGiKbGelSwitchLimbObj)orig );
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
	public IGiKbGelSwitchLimb getRec() {
		if( rec == null ) {
			rec = getOrigAsGelSwitchLimb().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelSwitchLimb value ) {
		if( rec != value ) {
			rec = value;
			requiredParentSwitch = null;
			requiredOwnerTenant = null;
		}
	}

	@Override
	public IGiKbGelSwitchLimb getGelSwitchLimbRec() {
		return( (IGiKbGelSwitchLimb)getRec() );
	}

	@Override
	public IGiKbGelSwitchLimbPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbGelSwitchLimbPKey value ) {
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
	public long getRequiredGelCacheId() {
		return( getPKey().getRequiredGelCacheId() );
	}

	@Override
	public long getRequiredGelInstId() {
		return( getPKey().getRequiredGelInstId() );
	}

	@Override
	public String getRequiredLimbName() {
		return( getPKey().getRequiredLimbName() );
	}

	@Override
	public void setRequiredLimbName(String value) {
		if ((getPKey().getRequiredLimbName() != value ) || ( getGelSwitchLimbRec().getRequiredLimbName() != value )) {
			getPKey().setRequiredLimbName(value);
			getGelSwitchLimbRec().setRequiredLimbName( value );
		}
	}

	@Override
	public String getRequiredLimbExpansion() {
		return( getGelSwitchLimbRec().getRequiredLimbExpansion() );
	}

	@Override
	public void setRequiredLimbExpansion( String value ) {
		if( getGelSwitchLimbRec().getRequiredLimbExpansion() != value ) {
			getGelSwitchLimbRec().setRequiredLimbExpansion( value );
		}
	}

	@Override
	public IGiKbGelSwitchObj getRequiredParentSwitch() {
		return( getRequiredParentSwitch( false ) );
	}

	@Override
	public IGiKbGelSwitchObj getRequiredParentSwitch( boolean forceRead ) {
		if( forceRead || ( requiredParentSwitch == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbGelSwitchObj obj = ((IGiKbSchemaObj)getOrigAsGelSwitchLimb().getSchema()).getGelSwitchTableObj().readGelSwitchByPIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredGelCacheId(),
					getPKey().getRequiredGelInstId() );
				requiredParentSwitch = obj;
			}
		}
		return( requiredParentSwitch );
	}

	@Override
	public void setRequiredParentSwitch( IGiKbGelSwitchObj value ) {
		if( rec == null ) {
			getGelSwitchLimbRec();
		}
		if( value != null ) {
			requiredParentSwitch = value;
			getGelSwitchLimbRec().setRequiredParentSwitch(value.getGelSwitchRec());
		}
		else {
			requiredParentSwitch = null;
			getGelSwitchLimbRec().setRequiredParentSwitch((IGiKbGelSwitch)null);
		}
		requiredParentSwitch = value;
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
				IGiKbTenantObj obj = ((IGiKbSchemaObj)getOrigAsGelSwitchLimb().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredOwnerTenant = obj;
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public void setRequiredOwnerTenant( IGiKbTenantObj value ) {
		if( rec == null ) {
			getGelSwitchLimbRec();
		}
		if( value != null ) {
			requiredOwnerTenant = value;
			getGelSwitchLimbRec().setRequiredOwnerTenant(value.getTenantRec());
		}
		requiredOwnerTenant = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredGelCacheId(getPKey().getRequiredGelCacheId());
			rec.getPKey().setRequiredGelInstId(getPKey().getRequiredGelInstId());
			rec.getPKey().setRequiredLimbName(getPKey().getRequiredLimbName());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredGelCacheId(rec.getPKey().getRequiredGelCacheId());
			getPKey().setRequiredGelInstId(rec.getPKey().getRequiredGelInstId());
			getPKey().setRequiredLimbName(rec.getPKey().getRequiredLimbName());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelSwitchLimb origRec = getOrigAsGelSwitchLimb().getGelSwitchLimbRec();
		IGiKbGelSwitchLimb myRec = getGelSwitchLimbRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelSwitchLimb origRec = getOrigAsGelSwitchLimb().getGelSwitchLimbRec();
		IGiKbGelSwitchLimb myRec = getGelSwitchLimbRec();
		myRec.set( origRec );
	}
}
