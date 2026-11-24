// Description: Java 25 edit object instance implementation for GiKb GenRule.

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

public class GiKbGenRuleEditObj
	extends GiKbGenItemEditObj

	implements IGiKbGenRuleEditObj
{
	protected IGiKbGelExecutableObj optionalComponentsBodyGel;

	public GiKbGenRuleEditObj( IGiKbGenRuleObj argOrig ) {
		super( argOrig );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGenRuleTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenRule" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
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
	public IGiKbGenItemObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGenRuleObj retobj = getSchema().getGenRuleTableObj().realiseGenRule( (IGiKbGenRuleObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGenRule().forget();
	}

	@Override
	public IGiKbGenItemObj create() {
		copyRecToOrig();
		IGiKbGenRuleObj retobj = ((IGiKbSchemaObj)getOrigAsGenRule().getSchema()).getGenRuleTableObj().createGenRule( getOrigAsGenRule() );
		if( retobj == getOrigAsGenRule() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGenItemEditObj update() {
		getSchema().getGenRuleTableObj().updateGenRule( (IGiKbGenRuleObj)this );
		return( null );
	}

	@Override
	public GiKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGenRuleTableObj().deleteGenRule( getOrigAsGenRule() );
		return( null );
	}

	@Override
	public IGiKbGenRuleTableObj getGenRuleTable() {
		return( orig.getSchema().getGenRuleTableObj() );
	}

	@Override
	public IGiKbGenRuleEditObj getEditAsGenRule() {
		return( (IGiKbGenRuleEditObj)this );
	}

	@Override
	public IGiKbGenRuleObj getOrigAsGenRule() {
		return( (IGiKbGenRuleObj)orig );
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			rec = getOrigAsGenRule().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( rec != value ) {
			super.setRec( value );
		}
	}

	@Override
	public IGiKbGenRule getGenRuleRec() {
		return( (IGiKbGenRule)getRec() );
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
	public String getRequiredDefinedNear() {
		return( getGenRuleRec().getRequiredDefinedNear() );
	}

	@Override
	public void setRequiredDefinedNear( String value ) {
		if( getGenRuleRec().getRequiredDefinedNear() != value ) {
			getGenRuleRec().setRequiredDefinedNear( value );
		}
	}

	@Override
	public String getRequiredBody() {
		return( getGenRuleRec().getRequiredBody() );
	}

	@Override
	public void setRequiredBody( String value ) {
		if( getGenRuleRec().getRequiredBody() != value ) {
			getGenRuleRec().setRequiredBody( value );
		}
	}

	@Override
	public Long getOptionalBodyTenantId() {
		return( getGenRuleRec().getOptionalBodyTenantId() );
	}

	@Override
	public void setOptionalBodyTenantId( Long value ) {
		if( getGenRuleRec().getOptionalBodyTenantId() != value ) {
			getGenRuleRec().setOptionalBodyTenantId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public Long getOptionalBodyGelCacheId() {
		return( getGenRuleRec().getOptionalBodyGelCacheId() );
	}

	@Override
	public void setOptionalBodyGelCacheId( Long value ) {
		if( getGenRuleRec().getOptionalBodyGelCacheId() != value ) {
			getGenRuleRec().setOptionalBodyGelCacheId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public Long getOptionalBodyGelId() {
		return( getGenRuleRec().getOptionalBodyGelId() );
	}

	@Override
	public void setOptionalBodyGelId( Long value ) {
		if( getGenRuleRec().getOptionalBodyGelId() != value ) {
			getGenRuleRec().setOptionalBodyGelId( value );
			optionalComponentsBodyGel = null;
		}
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel() {
		return( getOptionalComponentsBodyGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsBodyGel == null ) ) {
			boolean anyMissing = false;
			if( getGenRuleRec().getOptionalBodyTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenRule().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenRuleRec().getOptionalBodyTenantId(),
					getGenRuleRec().getOptionalBodyGelCacheId(),
					getGenRuleRec().getOptionalBodyGelId() );
				optionalComponentsBodyGel = obj;
			}
		}
		return( optionalComponentsBodyGel );
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGenRule origRec = getOrigAsGenRule().getGenRuleRec();
		IGiKbGenRule myRec = getGenRuleRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGenRule origRec = getOrigAsGenRule().getGenRuleRec();
		IGiKbGenRule myRec = getGenRuleRec();
		myRec.set( origRec );
	}
}
