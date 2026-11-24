// Description: Java 25 edit object instance implementation for GiKb Tool.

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

public class GiKbToolEditObj
	implements IGiKbToolEditObj
{
	protected IGiKbToolObj orig;
	protected IGiKbTool rec;
	protected IGiKbToolObj optionalLookupReplaces;

	public GiKbToolEditObj( IGiKbToolObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbTool origRec = orig.getRec();
		rec.set( origRec );
		optionalLookupReplaces = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getToolTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "Tool" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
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
	public IGiKbToolObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbToolObj retobj = getSchema().getToolTableObj().realiseTool( (IGiKbToolObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsTool().forget();
	}

	@Override
	public IGiKbToolObj read() {
		IGiKbToolObj retval = getOrigAsTool().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbToolObj read( boolean forceRead ) {
		IGiKbToolObj retval = getOrigAsTool().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbToolObj create() {
		copyRecToOrig();
		IGiKbToolObj retobj = ((IGiKbSchemaObj)getOrigAsTool().getSchema()).getToolTableObj().createTool( getOrigAsTool() );
		if( retobj == getOrigAsTool() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbToolEditObj update() {
		getSchema().getToolTableObj().updateTool( (IGiKbToolObj)this );
		return( null );
	}

	@Override
	public GiKbToolEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getToolTableObj().deleteTool( getOrigAsTool() );
		return( null );
	}

	@Override
	public IGiKbToolTableObj getToolTable() {
		return( orig.getSchema().getToolTableObj() );
	}

	@Override
	public IGiKbToolEditObj getEdit() {
		return( (IGiKbToolEditObj)this );
	}

	@Override
	public IGiKbToolEditObj getEditAsTool() {
		return( (IGiKbToolEditObj)this );
	}

	@Override
	public IGiKbToolEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbToolObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbToolObj getOrigAsTool() {
		return( (IGiKbToolObj)orig );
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
	public IGiKbTool getRec() {
		if( rec == null ) {
			rec = getOrigAsTool().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryTool().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbTool value ) {
		if( rec != value ) {
			rec = value;
			optionalLookupReplaces = null;
		}
	}

	@Override
	public IGiKbTool getToolRec() {
		return( (IGiKbTool)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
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
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(short value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public String getRequiredName() {
		return( getToolRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getToolRec().getRequiredName() != value ) {
			getToolRec().setRequiredName( value );
		}
	}

	@Override
	public Short getOptionalReplacesId() {
		return( getToolRec().getOptionalReplacesId() );
	}

	@Override
	public boolean getRequiredIsSupported() {
		return( getToolRec().getRequiredIsSupported() );
	}

	@Override
	public void setRequiredIsSupported( boolean value ) {
		if( getToolRec().getRequiredIsSupported() != value ) {
			getToolRec().setRequiredIsSupported( value );
		}
	}

	@Override
	public IGiKbToolObj getOptionalLookupReplaces() {
		return( getOptionalLookupReplaces( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupReplaces( boolean forceRead ) {
		if( forceRead || ( optionalLookupReplaces == null ) ) {
			boolean anyMissing = false;
			if( getToolRec().getOptionalReplacesId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsTool().getSchema()).getToolTableObj().readToolByIdIdx( getToolRec().getOptionalReplacesId() );
				optionalLookupReplaces = obj;
			}
		}
		return( optionalLookupReplaces );
	}

	@Override
	public void setOptionalLookupReplaces( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolRec();
		}
		if( value != null ) {
			optionalLookupReplaces = value;
			getToolRec().setOptionalLookupReplaces(value.getToolRec());
		}
		else {
			optionalLookupReplaces = null;
			getToolRec().setOptionalLookupReplaces((IGiKbTool)null);
		}
		optionalLookupReplaces = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbTool origRec = getOrigAsTool().getToolRec();
		IGiKbTool myRec = getToolRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbTool origRec = getOrigAsTool().getToolRec();
		IGiKbTool myRec = getToolRec();
		myRec.set( origRec );
	}
}
