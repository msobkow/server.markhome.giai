/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

public class CFGenKbGelSwitchLimbTableObj
	implements ICFGenKbGelSwitchLimbTableObj
{
	protected ICFGenKbSchemaObj schema;
	private Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> members;
	private Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> allGelSwitchLimb;
	private Map< CFGenKbGelSwitchLimbByTenantIdxKey,
		Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > > indexByTenantIdx;
	private Map< CFGenKbGelSwitchLimbBySwitchIdxKey,
		Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > > indexBySwitchIdx;
	public static String TABLE_NAME = "GelSwitchLimb";
	public static String TABLE_DBNAME = "gellimb";

	public CFGenKbGelSwitchLimbTableObj() {
		schema = null;
		members = new HashMap<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj>();
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
	}

	public CFGenKbGelSwitchLimbTableObj( ICFGenKbSchemaObj argSchema ) {
		schema = (ICFGenKbSchemaObj)argSchema;
		members = new HashMap<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj>();
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
	}

	public ICFGenKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFGenKbSchemaObj value ) {
		schema = (ICFGenKbSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( null );
	}


	public void minimizeMemory() {
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
		List<ICFGenKbGelSwitchLimbObj> toForget = new LinkedList<ICFGenKbGelSwitchLimbObj>();
		ICFGenKbGelSwitchLimbObj cur = null;
		Iterator<ICFGenKbGelSwitchLimbObj> iter = members.values().iterator();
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
	 *	CFGenKbGelSwitchLimbObj.
	 */
	public ICFGenKbGelSwitchLimbObj newInstance() {
		ICFGenKbGelSwitchLimbObj inst = new CFGenKbGelSwitchLimbObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbGelSwitchLimbObj.
	 */
	public ICFGenKbGelSwitchLimbEditObj newEditInstance( ICFGenKbGelSwitchLimbObj orig ) {
		ICFGenKbGelSwitchLimbEditObj edit = new CFGenKbGelSwitchLimbEditObj( orig );
		return( edit );
	}

	public ICFGenKbGelSwitchLimbObj realiseGelSwitchLimb( ICFGenKbGelSwitchLimbObj Obj ) {
		ICFGenKbGelSwitchLimbObj obj = Obj;
		CFGenKbGelSwitchLimbPKey pkey = obj.getPKey();
		ICFGenKbGelSwitchLimbObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFGenKbGelSwitchLimbObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				CFGenKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexBySwitchIdx != null ) {
				CFGenKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.remove( keepObj.getPKey() );
					if( mapSwitchIdx.size() <= 0 ) {
						indexBySwitchIdx.remove( keySwitchIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				CFGenKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySwitchIdx != null ) {
				CFGenKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelSwitchLimb != null ) {
				allGelSwitchLimb.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelSwitchLimb != null ) {
				allGelSwitchLimb.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				CFGenKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySwitchIdx != null ) {
				CFGenKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFGenKbGelSwitchLimbObj createGelSwitchLimb( ICFGenKbGelSwitchLimbObj Obj ) {
		ICFGenKbGelSwitchLimbObj obj = Obj;
		CFGenKbGelSwitchLimbBuff buff = obj.getGelSwitchLimbBuff();
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().createGelSwitchLimb(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFGenKbGelSwitchLimbObj readGelSwitchLimb( CFGenKbGelSwitchLimbPKey pkey ) {
		return( readGelSwitchLimb( pkey, false ) );
	}

	public ICFGenKbGelSwitchLimbObj readGelSwitchLimb( CFGenKbGelSwitchLimbPKey pkey, boolean forceRead ) {
		ICFGenKbGelSwitchLimbObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFGenKbGelSwitchLimbBuff readBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().readDerivedByPIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredGelCacheId(),
				pkey.getRequiredGelInstId(),
				pkey.getRequiredLimbName() );
			if( readBuff != null ) {
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFGenKbGelSwitchLimbObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbGelSwitchLimbObj readCachedGelSwitchLimb( CFGenKbGelSwitchLimbPKey pkey ) {
		ICFGenKbGelSwitchLimbObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeGelSwitchLimb( ICFGenKbGelSwitchLimbObj obj )
	{
		final String S_ProcName = "CFGenKbGelSwitchLimbTableObj.reallyDeepDisposeGelSwitchLimb() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFGenKbGelSwitchLimbPKey pkey = obj.getPKey();
		ICFGenKbGelSwitchLimbObj existing = readCachedGelSwitchLimb( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFGenKbGelSwitchLimbByTenantIdxKey keyTenantIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelSwitchLimbBySwitchIdxKey keySwitchIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
		keySwitchIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keySwitchIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );
		keySwitchIdx.setRequiredGelInstId( existing.getRequiredGelInstId() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexBySwitchIdx != null ) {
			if( indexBySwitchIdx.containsKey( keySwitchIdx ) ) {
				indexBySwitchIdx.get( keySwitchIdx ).remove( pkey );
				if( indexBySwitchIdx.get( keySwitchIdx ).size() <= 0 ) {
					indexBySwitchIdx.remove( keySwitchIdx );
				}
			}
		}


	}
	public void deepDisposeGelSwitchLimb( CFGenKbGelSwitchLimbPKey pkey ) {
		ICFGenKbGelSwitchLimbObj obj = readCachedGelSwitchLimb( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbGelSwitchLimbObj lockGelSwitchLimb( CFGenKbGelSwitchLimbPKey pkey ) {
		ICFGenKbGelSwitchLimbObj locked = null;
		CFGenKbGelSwitchLimbBuff lockBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getGelSwitchLimbTableObj().newInstance();
			locked.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFGenKbGelSwitchLimbObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockGelSwitchLimb", pkey );
		}
		return( locked );
	}

	public List<ICFGenKbGelSwitchLimbObj> readAllGelSwitchLimb() {
		return( readAllGelSwitchLimb( false ) );
	}

	public List<ICFGenKbGelSwitchLimbObj> readAllGelSwitchLimb( boolean forceRead ) {
		final String S_ProcName = "readAllGelSwitchLimb";
		if( ( allGelSwitchLimb == null ) || forceRead ) {
			Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> map = new HashMap<CFGenKbGelSwitchLimbPKey,ICFGenKbGelSwitchLimbObj>();
			allGelSwitchLimb = map;
			CFGenKbGelSwitchLimbBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().readAllDerived( schema.getAuthorization() );
			CFGenKbGelSwitchLimbBuff buff;
			ICFGenKbGelSwitchLimbObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelSwitchLimbObj realised = (ICFGenKbGelSwitchLimbObj)obj.realise();
			}
		}
		int len = allGelSwitchLimb.size();
		ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
		Iterator<ICFGenKbGelSwitchLimbObj> valIter = allGelSwitchLimb.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelSwitchLimbObj> readCachedAllGelSwitchLimb() {
		final String S_ProcName = "readCachedAllGelSwitchLimb";
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>();
		if( allGelSwitchLimb != null ) {
			int len = allGelSwitchLimb.size();
			ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
			Iterator<ICFGenKbGelSwitchLimbObj> valIter = allGelSwitchLimb.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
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
		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		return( readGelSwitchLimbByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			LimbName,
			false ) );
	}

	public ICFGenKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName, boolean forceRead )
	{
		CFGenKbGelSwitchLimbPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		ICFGenKbGelSwitchLimbObj obj = readGelSwitchLimb( pkey, forceRead );
		return( obj );
	}

	public List<ICFGenKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId )
	{
		return( readGelSwitchLimbByTenantIdx( TenantId,
			false ) );
	}

	public List<ICFGenKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSwitchLimbByTenantIdx";
		CFGenKbGelSwitchLimbByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelSwitchLimbByTenantIdxKey,
				Map< CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj>();
			ICFGenKbGelSwitchLimbObj obj;
			CFGenKbGelSwitchLimbBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().readDerivedByTenantIdx( schema.getAuthorization(),
				TenantId );
			CFGenKbGelSwitchLimbBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelSwitchLimbObj realised = (ICFGenKbGelSwitchLimbObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
		Iterator<ICFGenKbGelSwitchLimbObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelSwitchLimbBySwitchIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	public List<ICFGenKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSwitchLimbBySwitchIdx";
		CFGenKbGelSwitchLimbBySwitchIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict;
		if( indexBySwitchIdx == null ) {
			indexBySwitchIdx = new HashMap< CFGenKbGelSwitchLimbBySwitchIdxKey,
				Map< CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > >();
		}
		if( ( ! forceRead ) && indexBySwitchIdx.containsKey( key ) ) {
			dict = indexBySwitchIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj>();
			ICFGenKbGelSwitchLimbObj obj;
			CFGenKbGelSwitchLimbBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().readDerivedBySwitchIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId,
				GelInstId );
			CFGenKbGelSwitchLimbBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelSwitchLimbObj realised = (ICFGenKbGelSwitchLimbObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySwitchIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
		Iterator<ICFGenKbGelSwitchLimbObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFGenKbGelSwitchLimbObj readCachedGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		ICFGenKbGelSwitchLimbObj obj = null;
		CFGenKbGelSwitchLimbPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		obj = readCachedGelSwitchLimb( pkey );
		return( obj );
	}

	public List<ICFGenKbGelSwitchLimbObj> readCachedGelSwitchLimbByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelSwitchLimbByTenantIdx";
		CFGenKbGelSwitchLimbByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>();
		if( indexByTenantIdx != null ) {
			Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
				Iterator<ICFGenKbGelSwitchLimbObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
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
			ICFGenKbGelSwitchLimbObj obj;
			Iterator<ICFGenKbGelSwitchLimbObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFGenKbGelSwitchLimbObj> readCachedGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "readCachedGelSwitchLimbBySwitchIdx";
		CFGenKbGelSwitchLimbBySwitchIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		ArrayList<ICFGenKbGelSwitchLimbObj> arrayList = new ArrayList<ICFGenKbGelSwitchLimbObj>();
		if( indexBySwitchIdx != null ) {
			Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict;
			if( indexBySwitchIdx.containsKey( key ) ) {
				dict = indexBySwitchIdx.get( key );
				int len = dict.size();
				ICFGenKbGelSwitchLimbObj arr[] = new ICFGenKbGelSwitchLimbObj[len];
				Iterator<ICFGenKbGelSwitchLimbObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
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
			ICFGenKbGelSwitchLimbObj obj;
			Iterator<ICFGenKbGelSwitchLimbObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelSwitchLimbObj> cmp = new Comparator<ICFGenKbGelSwitchLimbObj>() {
			public int compare( ICFGenKbGelSwitchLimbObj lhs, ICFGenKbGelSwitchLimbObj rhs ) {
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
					CFGenKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					CFGenKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		ICFGenKbGelSwitchLimbObj obj = readCachedGelSwitchLimbByPIdx( TenantId,
				GelCacheId,
				GelInstId,
				LimbName );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeGelSwitchLimbByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelSwitchLimbByTenantIdx";
		ICFGenKbGelSwitchLimbObj obj;
		List<ICFGenKbGelSwitchLimbObj> arrayList = readCachedGelSwitchLimbByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelSwitchLimbObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "deepDisposeGelSwitchLimbBySwitchIdx";
		ICFGenKbGelSwitchLimbObj obj;
		List<ICFGenKbGelSwitchLimbObj> arrayList = readCachedGelSwitchLimbBySwitchIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelSwitchLimbObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFGenKbGelSwitchLimbObj updateGelSwitchLimb( ICFGenKbGelSwitchLimbObj Obj ) {
		ICFGenKbGelSwitchLimbObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().updateGelSwitchLimb( schema.getAuthorization(),
			Obj.getGelSwitchLimbBuff() );
		obj = (ICFGenKbGelSwitchLimbObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteGelSwitchLimb( ICFGenKbGelSwitchLimbObj Obj ) {
		ICFGenKbGelSwitchLimbObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().deleteGelSwitchLimb( schema.getAuthorization(),
			obj.getGelSwitchLimbBuff() );
		Obj.forget();
	}

	public void deleteGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		CFGenKbGelSwitchLimbPKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		ICFGenKbGelSwitchLimbObj obj = readGelSwitchLimb( pkey );
		if( obj != null ) {
			ICFGenKbGelSwitchLimbEditObj editObj = (ICFGenKbGelSwitchLimbEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFGenKbGelSwitchLimbEditObj)obj.beginEdit();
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
		deepDisposeGelSwitchLimbByPIdx( TenantId,
				GelCacheId,
				GelInstId,
				LimbName );
	}

	public void deleteGelSwitchLimbByTenantIdx( long TenantId )
	{
		CFGenKbGelSwitchLimbByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelSwitchLimbByTenantIdxKey,
				Map< CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict = indexByTenantIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().deleteGelSwitchLimbByTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFGenKbGelSwitchLimbObj> iter = dict.values().iterator();
			ICFGenKbGelSwitchLimbObj obj;
			List<ICFGenKbGelSwitchLimbObj> toForget = new LinkedList<ICFGenKbGelSwitchLimbObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().deleteGelSwitchLimbByTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeGelSwitchLimbByTenantIdx( TenantId );
	}

	public void deleteGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		CFGenKbGelSwitchLimbBySwitchIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelSwitchLimb().newSwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		if( indexBySwitchIdx == null ) {
			indexBySwitchIdx = new HashMap< CFGenKbGelSwitchLimbBySwitchIdxKey,
				Map< CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj > >();
		}
		if( indexBySwitchIdx.containsKey( key ) ) {
			Map<CFGenKbGelSwitchLimbPKey, ICFGenKbGelSwitchLimbObj> dict = indexBySwitchIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().deleteGelSwitchLimbBySwitchIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId,
				GelInstId );
			Iterator<ICFGenKbGelSwitchLimbObj> iter = dict.values().iterator();
			ICFGenKbGelSwitchLimbObj obj;
			List<ICFGenKbGelSwitchLimbObj> toForget = new LinkedList<ICFGenKbGelSwitchLimbObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySwitchIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelSwitchLimb().deleteGelSwitchLimbBySwitchIdx( schema.getAuthorization(),
				TenantId,
				GelCacheId,
				GelInstId );
		}
		deepDisposeGelSwitchLimbBySwitchIdx( TenantId,
				GelCacheId,
				GelInstId );
	}
}fcgenkbobj;
