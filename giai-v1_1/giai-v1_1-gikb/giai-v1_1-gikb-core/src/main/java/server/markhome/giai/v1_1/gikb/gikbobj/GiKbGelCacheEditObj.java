// Description: Java 25 edit object instance implementation for GiKb GelCache.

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
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public class GiKbGelCacheEditObj
	implements IGiKbGelCacheEditObj
{
	protected IGiKbGelCacheObj orig;
	protected IGiKbGelCache rec;
	protected IGiKbTenantObj requiredOwnerTenant;

	public GiKbGelCacheEditObj( IGiKbGelCacheObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbGelCache origRec = orig.getRec();
		rec.set( origRec );
		requiredOwnerTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelCacheTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelCache" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredGelCacheId();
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
	public IGiKbGelCacheObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGelCacheObj retobj = getSchema().getGelCacheTableObj().realiseGelCache( (IGiKbGelCacheObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelCache().forget();
	}

	@Override
	public IGiKbGelCacheObj read() {
		IGiKbGelCacheObj retval = getOrigAsGelCache().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelCacheObj read( boolean forceRead ) {
		IGiKbGelCacheObj retval = getOrigAsGelCache().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelCacheObj create() {
		copyRecToOrig();
		IGiKbGelCacheObj retobj = ((IGiKbSchemaObj)getOrigAsGelCache().getSchema()).getGelCacheTableObj().createGelCache( getOrigAsGelCache() );
		if( retobj == getOrigAsGelCache() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelCacheEditObj update() {
		getSchema().getGelCacheTableObj().updateGelCache( (IGiKbGelCacheObj)this );
		return( null );
	}

	@Override
	public GiKbGelCacheEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelCacheTableObj().deleteGelCache( getOrigAsGelCache() );
		return( null );
	}

	@Override
	public IGiKbGelCacheTableObj getGelCacheTable() {
		return( orig.getSchema().getGelCacheTableObj() );
	}

	@Override
	public IGiKbGelCacheEditObj getEdit() {
		return( (IGiKbGelCacheEditObj)this );
	}

	@Override
	public IGiKbGelCacheEditObj getEditAsGelCache() {
		return( (IGiKbGelCacheEditObj)this );
	}

	@Override
	public IGiKbGelCacheEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbGelCacheObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbGelCacheObj getOrigAsGelCache() {
		return( (IGiKbGelCacheObj)orig );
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
	public IGiKbGelCache getRec() {
		if( rec == null ) {
			rec = getOrigAsGelCache().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelCache value ) {
		if( rec != value ) {
			rec = value;
			requiredOwnerTenant = null;
		}
	}

	@Override
	public IGiKbGelCache getGelCacheRec() {
		return( (IGiKbGelCache)getRec() );
	}

	@Override
	public IGiKbGelCachePKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbGelCachePKey value ) {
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
	public void setRequiredGelCacheId(long value) {
		if ((getPKey().getRequiredGelCacheId() != value ) || ( getGelCacheRec().getRequiredGelCacheId() != value )) {
			getPKey().setRequiredGelCacheId(value);
			getGelCacheRec().setRequiredGelCacheId( value );
		}
	}

	@Override
	public String getRequiredCacheName() {
		return( getGelCacheRec().getRequiredCacheName() );
	}

	@Override
	public void setRequiredCacheName( String value ) {
		if( getGelCacheRec().getRequiredCacheName() != value ) {
			getGelCacheRec().setRequiredCacheName( value );
		}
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
				IGiKbTenantObj obj = ((IGiKbSchemaObj)getOrigAsGelCache().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredOwnerTenant = obj;
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public void setRequiredOwnerTenant( IGiKbTenantObj value ) {
		if( rec == null ) {
			getGelCacheRec();
		}
		if( value != null ) {
			requiredOwnerTenant = value;
			getGelCacheRec().setRequiredOwnerTenant(value.getTenantRec());
		}
		requiredOwnerTenant = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredGelCacheId(getPKey().getRequiredGelCacheId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredGelCacheId(rec.getPKey().getRequiredGelCacheId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelCache origRec = getOrigAsGelCache().getGelCacheRec();
		IGiKbGelCache myRec = getGelCacheRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelCache origRec = getOrigAsGelCache().getGelCacheRec();
		IGiKbGelCache myRec = getGelCacheRec();
		myRec.set( origRec );
	}

	public IGiKbGelInstructionObj lookupMacro( String macroBody ) {
		throw new CFLibUsageException( getClass(), "lookupMacro", "You are not allowed to manipulate macros while objects are being edited" );
	}

	public IGiKbGelInstructionObj rememberMacro( String macroBody, IGiKbGelInstructionObj gel ) {
		throw new CFLibUsageException( getClass(), "rememberMacro", "You are not allowed to manipulate macros while objects are being edited" );
	}

	public IGiKbGelExecutableObj lookupExecutable( String execName ) {
		throw new CFLibUsageException( getClass(), "lookupExecutable", "You are not allowed to manipulate macros while objects are being edited" );
	}

	public IGiKbGelExecutableObj rememberExecutable( String execName, IGiKbGelExecutableObj gel ) {
		throw new CFLibUsageException( getClass(), "rememberExecutable", "You are not allowed to manipulate macros while objects are being edited" );
	}
}
