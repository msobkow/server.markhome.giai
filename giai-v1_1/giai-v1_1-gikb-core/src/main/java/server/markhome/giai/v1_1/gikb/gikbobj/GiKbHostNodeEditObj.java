// Description: Java 25 edit object instance implementation for GiKb HostNode.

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

public class GiKbHostNodeEditObj
	implements IGiKbHostNodeEditObj
{
	protected IGiKbHostNodeObj orig;
	protected IGiKbHostNode rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected IGiKbClusterObj requiredContainerCluster;

	public GiKbHostNodeEditObj( IGiKbHostNodeObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbHostNode origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerCluster = null;
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbHostNode rec = getRec();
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
			IGiKbHostNode rec = getRec();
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
		return( ((IGiKbSchemaObj)orig.getSchema()).getHostNodeTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "HostNode" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbClusterObj scope = getRequiredContainerCluster();
		return( scope );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredHostName();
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
	public IGiKbHostNodeObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbHostNodeObj retobj = getSchema().getHostNodeTableObj().realiseHostNode( (IGiKbHostNodeObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsHostNode().forget();
	}

	@Override
	public IGiKbHostNodeObj read() {
		IGiKbHostNodeObj retval = getOrigAsHostNode().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbHostNodeObj read( boolean forceRead ) {
		IGiKbHostNodeObj retval = getOrigAsHostNode().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbHostNodeObj create() {
		copyRecToOrig();
		IGiKbHostNodeObj retobj = ((IGiKbSchemaObj)getOrigAsHostNode().getSchema()).getHostNodeTableObj().createHostNode( getOrigAsHostNode() );
		if( retobj == getOrigAsHostNode() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbHostNodeEditObj update() {
		getSchema().getHostNodeTableObj().updateHostNode( (IGiKbHostNodeObj)this );
		return( null );
	}

	@Override
	public GiKbHostNodeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getHostNodeTableObj().deleteHostNode( getOrigAsHostNode() );
		return( null );
	}

	@Override
	public IGiKbHostNodeTableObj getHostNodeTable() {
		return( orig.getSchema().getHostNodeTableObj() );
	}

	@Override
	public IGiKbHostNodeEditObj getEdit() {
		return( (IGiKbHostNodeEditObj)this );
	}

	@Override
	public IGiKbHostNodeEditObj getEditAsHostNode() {
		return( (IGiKbHostNodeEditObj)this );
	}

	@Override
	public IGiKbHostNodeEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbHostNodeObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbHostNodeObj getOrigAsHostNode() {
		return( (IGiKbHostNodeObj)orig );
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
	public IGiKbHostNode getRec() {
		if( rec == null ) {
			rec = getOrigAsHostNode().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbHostNode value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerCluster = null;
		}
	}

	@Override
	public IGiKbHostNode getHostNodeRec() {
		return( (IGiKbHostNode)getRec() );
	}

	@Override
	public IGiKbHostNodePKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbHostNodePKey value ) {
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
	public long getRequiredHostNodeId() {
		return( getPKey().getRequiredHostNodeId() );
	}

	@Override
	public void setRequiredHostNodeId(long value) {
		if ((getPKey().getRequiredHostNodeId() != value ) || ( getHostNodeRec().getRequiredHostNodeId() != value )) {
			getPKey().setRequiredHostNodeId(value);
			getHostNodeRec().setRequiredHostNodeId( value );
		}
	}

	@Override
	public String getRequiredDescription() {
		return( getHostNodeRec().getRequiredDescription() );
	}

	@Override
	public void setRequiredDescription( String value ) {
		if( getHostNodeRec().getRequiredDescription() != value ) {
			getHostNodeRec().setRequiredDescription( value );
		}
	}

	@Override
	public String getRequiredHostName() {
		return( getHostNodeRec().getRequiredHostName() );
	}

	@Override
	public void setRequiredHostName( String value ) {
		if( getHostNodeRec().getRequiredHostName() != value ) {
			getHostNodeRec().setRequiredHostName( value );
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
				IGiKbClusterObj obj = ((IGiKbSchemaObj)getOrigAsHostNode().getSchema()).getClusterTableObj().readClusterByIdIdx( getPKey().getRequiredClusterId() );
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
			getHostNodeRec();
		}
		if( value != null ) {
			requiredContainerCluster = value;
			getHostNodeRec().setRequiredContainerCluster(value.getClusterRec());
		}
		requiredContainerCluster = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredClusterId(getPKey().getRequiredClusterId());
			rec.getPKey().setRequiredHostNodeId(getPKey().getRequiredHostNodeId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredClusterId(rec.getPKey().getRequiredClusterId());
			getPKey().setRequiredHostNodeId(rec.getPKey().getRequiredHostNodeId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbHostNode origRec = getOrigAsHostNode().getHostNodeRec();
		IGiKbHostNode myRec = getHostNodeRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbHostNode origRec = getOrigAsHostNode().getHostNodeRec();
		IGiKbHostNode myRec = getHostNodeRec();
		myRec.set( origRec );
	}
}
