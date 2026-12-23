// Description: Java 25 Table Object implementation for HostNode.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbHostNodeTableObj
	implements IGiKbHostNodeTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbHostNode.CLASS_CODE;
	protected static final int backingClassCode = IGiKbHostNode.CLASS_CODE;
	private Map<IGiKbHostNodePKey, IGiKbHostNodeObj> members;
	private Map<IGiKbHostNodePKey, IGiKbHostNodeObj> allHostNode;
	private Map< IGiKbHostNodeByClusterIdxKey,
		Map<IGiKbHostNodePKey, IGiKbHostNodeObj > > indexByClusterIdx;
	private Map< IGiKbHostNodeByUDescrIdxKey,
		IGiKbHostNodeObj > indexByUDescrIdx;
	private Map< IGiKbHostNodeByHostNameIdxKey,
		IGiKbHostNodeObj > indexByHostNameIdx;
	public static String TABLE_NAME = "HostNode";
	public static String TABLE_DBNAME = "hostnode";

	public GiKbHostNodeTableObj() {
		schema = null;
		members = new HashMap<IGiKbHostNodePKey, IGiKbHostNodeObj>();
		allHostNode = null;
		indexByClusterIdx = null;
		indexByUDescrIdx = null;
		indexByHostNameIdx = null;
	}

	public GiKbHostNodeTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbHostNodePKey, IGiKbHostNodeObj>();
		allHostNode = null;
		indexByClusterIdx = null;
		indexByUDescrIdx = null;
		indexByHostNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbHostNodeTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbHostNodeTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allHostNode = null;
		indexByClusterIdx = null;
		indexByUDescrIdx = null;
		indexByHostNameIdx = null;
		List<IGiKbHostNodeObj> toForget = new LinkedList<IGiKbHostNodeObj>();
		IGiKbHostNodeObj cur = null;
		Iterator<IGiKbHostNodeObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbHostNodeObj.
	 */
	@Override
	public IGiKbHostNodeObj newInstance() {
		IGiKbHostNodeObj inst = new GiKbHostNodeObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbHostNodeObj.
	 */
	@Override
	public IGiKbHostNodeEditObj newEditInstance( IGiKbHostNodeObj orig ) {
		IGiKbHostNodeEditObj edit = new GiKbHostNodeEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbHostNodeObj constructByClassCode( int backingClassCode ) {
		IGiKbHostNodeObj obj = null;
		if( backingClassCode == IGiKbHostNode.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getHostNodeTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj realiseHostNode( IGiKbHostNodeObj Obj ) {
		IGiKbHostNodeObj obj = Obj;
		IGiKbHostNodePKey pkey = obj.getPKey();
		IGiKbHostNodeObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbHostNodeObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbHostNodeByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbHostNodePKey, IGiKbHostNodeObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByUDescrIdx != null ) {
				IGiKbHostNodeByUDescrIdxKey keyUDescrIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
				keyUDescrIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUDescrIdx.setRequiredDescription( keepObj.getRequiredDescription() );
				indexByUDescrIdx.remove( keyUDescrIdx );
			}

			if( indexByHostNameIdx != null ) {
				IGiKbHostNodeByHostNameIdxKey keyHostNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
				keyHostNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyHostNameIdx.setRequiredHostName( keepObj.getRequiredHostName() );
				indexByHostNameIdx.remove( keyHostNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbHostNodeByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbHostNodePKey, IGiKbHostNodeObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUDescrIdx != null ) {
				IGiKbHostNodeByUDescrIdxKey keyUDescrIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
				keyUDescrIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUDescrIdx.setRequiredDescription( keepObj.getRequiredDescription() );
				indexByUDescrIdx.put( keyUDescrIdx, keepObj );
			}

			if( indexByHostNameIdx != null ) {
				IGiKbHostNodeByHostNameIdxKey keyHostNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
				keyHostNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyHostNameIdx.setRequiredHostName( keepObj.getRequiredHostName() );
				indexByHostNameIdx.put( keyHostNameIdx, keepObj );
			}

			if( allHostNode != null ) {
				allHostNode.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allHostNode != null ) {
				allHostNode.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbHostNodeByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbHostNodePKey, IGiKbHostNodeObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUDescrIdx != null ) {
				IGiKbHostNodeByUDescrIdxKey keyUDescrIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
				keyUDescrIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUDescrIdx.setRequiredDescription( keepObj.getRequiredDescription() );
				indexByUDescrIdx.put( keyUDescrIdx, keepObj );
			}

			if( indexByHostNameIdx != null ) {
				IGiKbHostNodeByHostNameIdxKey keyHostNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
				keyHostNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyHostNameIdx.setRequiredHostName( keepObj.getRequiredHostName() );
				indexByHostNameIdx.put( keyHostNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbHostNodeObj createHostNode( IGiKbHostNodeObj Obj ) {
		IGiKbHostNodeObj obj = Obj;
		IGiKbHostNode rec = obj.getHostNodeRec();
		schema.getGiKbBackingStore().getTableHostNode().createHostNode(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readHostNode( IGiKbHostNodePKey pkey ) {
		return( readHostNode( pkey, false ) );
	}

	@Override
	public IGiKbHostNodeObj readHostNode( IGiKbHostNodePKey pkey, boolean forceRead ) {
		IGiKbHostNodeObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbHostNode readRec = schema.getGiKbBackingStore().getTableHostNode().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredHostNodeId() );
			if( readRec != null ) {
				obj = schema.getHostNodeTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbHostNodeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readHostNode( long ClusterId,
		long HostNodeId ) {
		return( readHostNode( ClusterId,
			HostNodeId, false ) );
	}

	@Override
	public IGiKbHostNodeObj readHostNode( long ClusterId,
		long HostNodeId, boolean forceRead ) {
		IGiKbHostNodeObj obj = null;
		IGiKbHostNode readRec = schema.getGiKbBackingStore().getTableHostNode().readDerivedByIdIdx( null,
			ClusterId,
			HostNodeId );
		if( readRec != null ) {
				obj = schema.getHostNodeTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbHostNodeObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readCachedHostNode( IGiKbHostNodePKey pkey ) {
		IGiKbHostNodeObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeHostNode( IGiKbHostNodeObj obj )
	{
		final String S_ProcName = "GiKbHostNodeTableObj.reallyDeepDisposeHostNode() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbHostNodePKey pkey = obj.getPKey();
		IGiKbHostNodeObj existing = readCachedHostNode( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbHostNodeByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbHostNodeByUDescrIdxKey keyUDescrIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		IGiKbHostNodeByHostNameIdxKey keyHostNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
		keyHostNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyHostNameIdx.setRequiredHostName( existing.getRequiredHostName() );



		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByUDescrIdx != null ) {
			indexByUDescrIdx.remove( keyUDescrIdx );
		}

		if( indexByHostNameIdx != null ) {
			indexByHostNameIdx.remove( keyHostNameIdx );
		}


	}
	@Override
	public void deepDisposeHostNode( IGiKbHostNodePKey pkey ) {
		IGiKbHostNodeObj obj = readCachedHostNode( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbHostNodeObj lockHostNode( IGiKbHostNodePKey pkey ) {
		IGiKbHostNodeObj locked = null;
		IGiKbHostNode lockRec = schema.getGiKbBackingStore().getTableHostNode().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getHostNodeTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbHostNodeObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockHostNode", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbHostNodeObj> readAllHostNode() {
		return( readAllHostNode( false ) );
	}

	@Override
	public List<IGiKbHostNodeObj> readAllHostNode( boolean forceRead ) {
		final String S_ProcName = "readAllHostNode";
		if( ( allHostNode == null ) || forceRead ) {
			Map<IGiKbHostNodePKey, IGiKbHostNodeObj> map = new HashMap<IGiKbHostNodePKey,IGiKbHostNodeObj>();
			allHostNode = map;
			IGiKbHostNode[] recList = schema.getGiKbBackingStore().getTableHostNode().readAllDerived( null );
			IGiKbHostNode rec;
			IGiKbHostNodeObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbHostNodeObj realised = (IGiKbHostNodeObj)obj.realise();
			}
		}
		int len = allHostNode.size();
		IGiKbHostNodeObj arr[] = new IGiKbHostNodeObj[len];
		Iterator<IGiKbHostNodeObj> valIter = allHostNode.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbHostNodeObj> arrayList = new ArrayList<IGiKbHostNodeObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbHostNodeObj> cmp = new Comparator<IGiKbHostNodeObj>() {
			@Override
			public int compare( IGiKbHostNodeObj lhs, IGiKbHostNodeObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbHostNodePKey lhsPKey = lhs.getPKey();
					IGiKbHostNodePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbHostNodeObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbHostNodeObj> readCachedAllHostNode() {
		final String S_ProcName = "readCachedAllHostNode";
		ArrayList<IGiKbHostNodeObj> arrayList = new ArrayList<IGiKbHostNodeObj>();
		if( allHostNode != null ) {
			int len = allHostNode.size();
			IGiKbHostNodeObj arr[] = new IGiKbHostNodeObj[len];
			Iterator<IGiKbHostNodeObj> valIter = allHostNode.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbHostNodeObj> cmp = new Comparator<IGiKbHostNodeObj>() {
			public int compare( IGiKbHostNodeObj lhs, IGiKbHostNodeObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbHostNodePKey lhsPKey = lhs.getPKey();
					IGiKbHostNodePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByIdIdx( long ClusterId,
		long HostNodeId )
	{
		return( readHostNodeByIdIdx( ClusterId,
			HostNodeId,
			false ) );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByIdIdx( long ClusterId,
		long HostNodeId, boolean forceRead )
	{
		IGiKbHostNodePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredHostNodeId( HostNodeId );
		IGiKbHostNodeObj obj = readHostNode( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbHostNodeObj> readHostNodeByClusterIdx( long ClusterId )
	{
		return( readHostNodeByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbHostNodeObj> readHostNodeByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readHostNodeByClusterIdx";
		IGiKbHostNodeByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbHostNodePKey, IGiKbHostNodeObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbHostNodeByClusterIdxKey,
				Map< IGiKbHostNodePKey, IGiKbHostNodeObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbHostNodePKey, IGiKbHostNodeObj>();
			IGiKbHostNodeObj obj;
			IGiKbHostNode[] recList = schema.getGiKbBackingStore().getTableHostNode().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbHostNode rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getHostNodeTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbHostNodeObj realised = (IGiKbHostNodeObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbHostNodeObj arr[] = new IGiKbHostNodeObj[len];
		Iterator<IGiKbHostNodeObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbHostNodeObj> arrayList = new ArrayList<IGiKbHostNodeObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbHostNodeObj> cmp = new Comparator<IGiKbHostNodeObj>() {
			@Override
			public int compare( IGiKbHostNodeObj lhs, IGiKbHostNodeObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbHostNodePKey lhsPKey = lhs.getPKey();
					IGiKbHostNodePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbHostNodeObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByUDescrIdx( long ClusterId,
		String Description )
	{
		return( readHostNodeByUDescrIdx( ClusterId,
			Description,
			false ) );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByUDescrIdx( long ClusterId,
		String Description, boolean forceRead )
	{
		if( indexByUDescrIdx == null ) {
			indexByUDescrIdx = new HashMap< IGiKbHostNodeByUDescrIdxKey,
				IGiKbHostNodeObj >();
		}
		IGiKbHostNodeByUDescrIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredDescription( Description );
		IGiKbHostNodeObj obj = null;
		if( ( ! forceRead ) && indexByUDescrIdx.containsKey( key ) ) {
			obj = indexByUDescrIdx.get( key );
		}
		else {
			IGiKbHostNode rec = schema.getGiKbBackingStore().getTableHostNode().readDerivedByUDescrIdx( null,
				ClusterId,
				Description );
			if( rec != null ) {
				obj = schema.getHostNodeTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbHostNodeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByHostNameIdx( long ClusterId,
		String HostName )
	{
		return( readHostNodeByHostNameIdx( ClusterId,
			HostName,
			false ) );
	}

	@Override
	public IGiKbHostNodeObj readHostNodeByHostNameIdx( long ClusterId,
		String HostName, boolean forceRead )
	{
		if( indexByHostNameIdx == null ) {
			indexByHostNameIdx = new HashMap< IGiKbHostNodeByHostNameIdxKey,
				IGiKbHostNodeObj >();
		}
		IGiKbHostNodeByHostNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostName( HostName );
		IGiKbHostNodeObj obj = null;
		if( ( ! forceRead ) && indexByHostNameIdx.containsKey( key ) ) {
			obj = indexByHostNameIdx.get( key );
		}
		else {
			IGiKbHostNode rec = schema.getGiKbBackingStore().getTableHostNode().readDerivedByHostNameIdx( null,
				ClusterId,
				HostName );
			if( rec != null ) {
				obj = schema.getHostNodeTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbHostNodeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readCachedHostNodeByIdIdx( long ClusterId,
		long HostNodeId )
	{
		IGiKbHostNodeObj obj = null;
		IGiKbHostNodePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredHostNodeId( HostNodeId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredHostNodeId( HostNodeId );
		obj = readCachedHostNode( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbHostNodeObj> readCachedHostNodeByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedHostNodeByClusterIdx";
		IGiKbHostNodeByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbHostNodeObj> arrayList = new ArrayList<IGiKbHostNodeObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbHostNodePKey, IGiKbHostNodeObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbHostNodeObj arr[] = new IGiKbHostNodeObj[len];
				Iterator<IGiKbHostNodeObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbHostNodeObj obj;
			Iterator<IGiKbHostNodeObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbHostNodeObj> cmp = new Comparator<IGiKbHostNodeObj>() {
			@Override
			public int compare( IGiKbHostNodeObj lhs, IGiKbHostNodeObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbHostNodePKey lhsPKey = lhs.getPKey();
					IGiKbHostNodePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbHostNodeObj readCachedHostNodeByUDescrIdx( long ClusterId,
		String Description )
	{
		IGiKbHostNodeObj obj = null;
		IGiKbHostNodeByUDescrIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredDescription( Description );
		if( indexByUDescrIdx != null ) {
			if( indexByUDescrIdx.containsKey( key ) ) {
				obj = indexByUDescrIdx.get( key );
			}
			else {
				Iterator<IGiKbHostNodeObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbHostNodeObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public IGiKbHostNodeObj readCachedHostNodeByHostNameIdx( long ClusterId,
		String HostName )
	{
		IGiKbHostNodeObj obj = null;
		IGiKbHostNodeByHostNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostName( HostName );
		if( indexByHostNameIdx != null ) {
			if( indexByHostNameIdx.containsKey( key ) ) {
				obj = indexByHostNameIdx.get( key );
			}
			else {
				Iterator<IGiKbHostNodeObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbHostNodeObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public void deepDisposeHostNodeByIdIdx( long ClusterId,
		long HostNodeId )
	{
		IGiKbHostNodeObj obj = readCachedHostNodeByIdIdx( ClusterId,
				HostNodeId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeHostNodeByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeHostNodeByClusterIdx";
		IGiKbHostNodeObj obj;
		List<IGiKbHostNodeObj> arrayList = readCachedHostNodeByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbHostNodeObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeHostNodeByUDescrIdx( long ClusterId,
		String Description )
	{
		IGiKbHostNodeObj obj = readCachedHostNodeByUDescrIdx( ClusterId,
				Description );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeHostNodeByHostNameIdx( long ClusterId,
		String HostName )
	{
		IGiKbHostNodeObj obj = readCachedHostNodeByHostNameIdx( ClusterId,
				HostName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbHostNodeObj updateHostNode( IGiKbHostNodeObj Obj ) {
		IGiKbHostNodeObj obj = Obj;
		schema.getGiKbBackingStore().getTableHostNode().updateHostNode( null,
			Obj.getHostNodeRec() );
		obj = (IGiKbHostNodeObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteHostNode( IGiKbHostNodeObj Obj ) {
		IGiKbHostNodeObj obj = Obj;
		schema.getGiKbBackingStore().getTableHostNode().deleteHostNode( null,
			obj.getHostNodeRec() );
		Obj.forget();
	}

	@Override
	public void deleteHostNodeByIdIdx( long ClusterId,
		long HostNodeId )
	{
		IGiKbHostNodeObj obj = readHostNode(ClusterId,
				HostNodeId);
		if( obj != null ) {
			IGiKbHostNodeEditObj editObj = (IGiKbHostNodeEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbHostNodeEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeHostNodeByIdIdx( ClusterId,
				HostNodeId );
	}

	@Override
	public void deleteHostNodeByClusterIdx( long ClusterId )
	{
		IGiKbHostNodeByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbHostNodeByClusterIdxKey,
				Map< IGiKbHostNodePKey, IGiKbHostNodeObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbHostNodePKey, IGiKbHostNodeObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbHostNodeObj> iter = dict.values().iterator();
			IGiKbHostNodeObj obj;
			List<IGiKbHostNodeObj> toForget = new LinkedList<IGiKbHostNodeObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByClusterIdx( null,
				ClusterId );
		}
		deepDisposeHostNodeByClusterIdx( ClusterId );
	}

	@Override
	public void deleteHostNodeByUDescrIdx( long ClusterId,
		String Description )
	{
		if( indexByUDescrIdx == null ) {
			indexByUDescrIdx = new HashMap< IGiKbHostNodeByUDescrIdxKey,
				IGiKbHostNodeObj >();
		}
		IGiKbHostNodeByUDescrIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByUDescrIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredDescription( Description );
		IGiKbHostNodeObj obj = null;
		if( indexByUDescrIdx.containsKey( key ) ) {
			obj = indexByUDescrIdx.get( key );
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByUDescrIdx( null,
				ClusterId,
				Description );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByUDescrIdx( null,
				ClusterId,
				Description );
		}
		deepDisposeHostNodeByUDescrIdx( ClusterId,
				Description );
	}

	@Override
	public void deleteHostNodeByHostNameIdx( long ClusterId,
		String HostName )
	{
		if( indexByHostNameIdx == null ) {
			indexByHostNameIdx = new HashMap< IGiKbHostNodeByHostNameIdxKey,
				IGiKbHostNodeObj >();
		}
		IGiKbHostNodeByHostNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryHostNode().newByHostNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostName( HostName );
		IGiKbHostNodeObj obj = null;
		if( indexByHostNameIdx.containsKey( key ) ) {
			obj = indexByHostNameIdx.get( key );
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByHostNameIdx( null,
				ClusterId,
				HostName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableHostNode().deleteHostNodeByHostNameIdx( null,
				ClusterId,
				HostName );
		}
		deepDisposeHostNodeByHostNameIdx( ClusterId,
				HostName );
	}
}
